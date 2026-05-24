package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpelDAO {
    private final DatabaseConnection databaseConnection;
    private boolean heeftRecenteSpellen;

    public SpelDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Spel spel, int laatsteWorp, int resterendeTimerSeconden) {
        String sql = """
            INSERT INTO spel (
                speel_tijd,
                datum_spel,
                bord_grootte,
                moeilijkheid_naam,
                modus_naam,
                gewonnen_speler_id,
                start_speler_id,
                spel_status,
                huidige_speler_id,
                laatste_worp,
                resterende_timer_seconden,
                tips_tijdens_spel
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                statement.setTime(1, Time.valueOf(spel.getSpelTijd()));
                statement.setDate(2, Date.valueOf(spel.getDatum()));
                statement.setString(3, spel.getBordGrootte().name());
                if (spel.getMoeilijkheid() != null) {
                    statement.setString(4, spel.getMoeilijkheid().name());
                } else {
                    // Bij een spel zonder computer bewaren we "SPELER" als moeilijkheid.
                    statement.setString(4, Moeilijkheidsgraad.SPELER.name());
                }
                statement.setString(5, spel.getModus().name());

                if (spel.getGewonnenSpeler() != null) {
                    statement.setInt(6, spel.getGewonnenSpeler().getSpelerId());
                } else {
                    statement.setNull(6, Types.INTEGER);
                }

                statement.setInt(7, spel.getStartSpeler().getSpelerId());
                statement.setString(8, "GESTART");
                statement.setInt(9, spel.getHuidigeSpeler().getSpelerId());
                statement.setInt(10, laatsteWorp);
                if (spel.getModus() == Modus.KINGS_QUEST || spel.getModus() == Modus.TIME_RUN) {
                    statement.setInt(11, resterendeTimerSeconden);
                } else {
                    statement.setNull(11, Types.INTEGER);
                }
                statement.setBoolean(12, spel.isTipsTijdensSpelActief());
                statement.executeUpdate();

                try (ResultSet resultSet = statement.getGeneratedKeys()) {
                    if (resultSet.next()) {
                        spel.setSpelId(resultSet.getInt(1));
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Spel opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }
    public List<String> retrieveAll() throws SQLException {
        List<String> spellen = new ArrayList<>();
        Connection connection = databaseConnection.getConnection();

        if (connection == null) {
            throw new SQLException("geen databank gevonden");
        } else {
            Statement statement = connection.createStatement();
            try {
                ResultSet results = statement.executeQuery(
                        "SELECT speler1.speler_naam as naamP1, speler2.speler_naam as naamP2, " +
                                "speler1.score as scoreP1, speler2.score as scoreP2, " +
                                "s.spel_id, bord_grootte, w.speler_naam as winnaar, " +
                                "st.speler_naam as startspeler, modus_naam, datum_spel " +
                                "FROM spel s " +
                                "LEFT JOIN speler w on s.gewonnen_speler_id = w.speler_id " +
                                "INNER JOIN speler st on s.start_speler_id = st.speler_id " +
                                "LEFT JOIN (SELECT ssi2.spel_id, speler_naam, totale_score as score " +
                                "           FROM speler_spel_info ssi2 " +
                                "           INNER JOIN speler sp on ssi2.speler_id = sp.speler_id " +
                                "           WHERE speler_gender = 'MANNEN') speler1 on speler1.spel_id = s.spel_id " +
                                "LEFT JOIN (SELECT ssi2.spel_id, speler_naam, totale_score as score " +
                                "           FROM speler_spel_info ssi2 " +
                                "           INNER JOIN speler sp on ssi2.speler_id = sp.speler_id " +
                                "           WHERE speler_gender = 'VROUWEN') speler2 on speler2.spel_id = s.spel_id " +
                                "WHERE s.datum_spel >= CURRENT_DATE - INTERVAL '3 days' " +
                                "ORDER BY s.datum_spel DESC"
                );
                while (results.next()) {
                    heeftRecenteSpellen = true;
                    String bordgrootte = results.getString("bord_grootte");
                    String winnaar = results.getString("winnaar");
                    String startspeler = results.getString("startspeler");
                    String modus = results.getString("modus_naam");
                    Date datumSpel = results.getDate("datum_spel");

                    if (datumSpel == null) {
                        datumSpel = Date.valueOf("2000-01-01");
                    }

                    String naamP1 = results.getString("naamP1");
                    String naamP2 = results.getString("naamP2");
                    int scoreP1 = results.getInt("scoreP1");
                    int scoreP2 = results.getInt("scoreP2");

                    if (naamP1 == null) naamP1 = "-";
                    if (naamP2 == null) naamP2 = "-";
                    if (winnaar == null) winnaar = "N/B";
                    if (startspeler == null) startspeler = "-";
                    if (modus == null) modus = "-";
                    if (bordgrootte == null) bordgrootte = "-";

                    String res = naamP1 + ";" + scoreP1 + ";" + naamP2 + ";" + scoreP2 + ";" +
                            bordgrootte + ";" + startspeler + ";" + winnaar + ";" + modus + ";" + datumSpel;
                    spellen.add(res);
                }
                if (!heeftRecenteSpellen) {
                    spellen.add("Geen recente spellen gevonden. Niemand heeft gespeeld in de laatste 3 dagen.");
                }

            } catch (SQLException e) {
                System.err.println("Er is een probleem met het ophalen van recente spellen" + e.getMessage());
            }
        }

        return spellen;
    }
    public List<String> retrieveAllSorted(String volgorde, boolean asc) throws SQLException {
        List<String> spellen = new ArrayList<>();
        Connection connection = databaseConnection.getConnection();

        if (connection == null) {
            throw new SQLException("geen databank gevonden");
        } else {
            Statement statement = connection.createStatement();

            String volgInQuery = switch (volgorde) {
                case "naamP1" -> "naamP1";
                case "naamP2" -> "naamP2";
                case "scoreP1" -> "scoreP1";
                case "scoreP2" -> "scoreP2";
                case "bordgrootte" -> "bord_grootte";
                case "winnaar" -> "winnaar";
                case "startspeler" -> "startspeler";
                case "modus" -> "modus_naam";
                case "datum" -> "datum_spel";
                default -> throw new SQLException("Intern probleem met sortering");
            };

            try {
                ResultSet results = statement.executeQuery(
                        "SELECT speler1.speler_naam as naamP1, speler2.speler_naam as naamP2, " +
                                "speler1.score as scoreP1, speler2.score as scoreP2, " +
                                "s.spel_id, bord_grootte, w.speler_naam as winnaar, " +
                                "st.speler_naam as startspeler, modus_naam, datum_spel " +
                                "FROM spel s " +
                                "LEFT JOIN speler w on s.gewonnen_speler_id = w.speler_id " +
                                "INNER JOIN speler st on s.start_speler_id = st.speler_id " +
                                "LEFT JOIN (SELECT ssi2.spel_id, speler_naam, totale_score as score " +
                                "           FROM speler_spel_info ssi2 " +
                                "           INNER JOIN speler sp on ssi2.speler_id = sp.speler_id " +
                                "           WHERE speler_gender = 'MANNEN') speler1 on speler1.spel_id = s.spel_id " +
                                "LEFT JOIN (SELECT ssi2.spel_id, speler_naam, totale_score as score " +
                                "           FROM speler_spel_info ssi2 " +
                                "           INNER JOIN speler sp on ssi2.speler_id = sp.speler_id " +
                                "           WHERE speler_gender = 'VROUWEN') speler2 on speler2.spel_id = s.spel_id " +
                                "WHERE s.datum_spel >= CURRENT_DATE - INTERVAL '3 days' " +
                                "ORDER BY " + volgInQuery + (asc ? " ASC" : " DESC")
                );
                while (results.next()) {
                    heeftRecenteSpellen = true;
                    String bordgrootte = results.getString("bord_grootte");
                    String winnaar = results.getString("winnaar");
                    String startspeler = results.getString("startspeler");
                    String modus = results.getString("modus_naam");
                    Date datumSpel = results.getDate("datum_spel");
                    String naamP1 = results.getString("naamP1");
                    String naamP2 = results.getString("naamP2");
                    int scoreP1 = results.getInt("scoreP1");
                    int scoreP2 = results.getInt("scoreP2");

                    if (naamP1 == null) naamP1 = "-";
                    if (naamP2 == null) naamP2 = "-";
                    if (winnaar == null) winnaar = "N/B";
                    if (startspeler == null) startspeler = "-";
                    if (modus == null) modus = "-";
                    if (bordgrootte == null) bordgrootte = "-";

                    String res = naamP1 + ";" + scoreP1 + ";" + naamP2 + ";" + scoreP2 + ";" +
                            bordgrootte + ";" + startspeler + ";" + winnaar + ";" + modus + ";" + datumSpel;
                    spellen.add(res);

                }
                if (!heeftRecenteSpellen) {
                    spellen.add("Geen recente spellen gevonden. Niemand heeft gespeeld in de laatste 3 dagen.");
                }

            } catch (SQLException e) {
                System.err.println("Er is een probleem met het ophalen van recente spellen" + e.getMessage());
            }
        }

        return spellen;
    }


    /**
     * Past de status van een bestaand spel aan in de databank.
     *
     * <p>Deze methode wordt gebruikt om een spel bijvoorbeeld te pauzeren
     * of te voltooien. Daarbij worden ook de huidige speler, de laatste worp,
     * de timerwaarde en eventueel de winnaar opgeslagen.
     *
     * @param spelId het ID van het spel
     * @param spelStatus de nieuwe status van het spel
     * @param huidigeSpelerId het ID van de huidige speler, of {@code null}
     * @param laatsteWorp de laatst geworpen dobbelwaarde
     * @param resterendeTimerSeconden het aantal resterende seconden van de timer
     * @param gewonnenSpelerId het ID van de winnaar, of {@code null}
     */
    public void updateSpelStatus(int spelId,
                                 String spelStatus,
                                 Integer huidigeSpelerId,
                                 int laatsteWorp,
                                 int resterendeTimerSeconden,
                                 Integer gewonnenSpelerId,
                                 boolean tipsTijdensSpel) {

        String sql = """
            UPDATE spel
            SET spel_status = ?,
                huidige_speler_id = ?,
                laatste_worp = ?,
                resterende_timer_seconden = ?,
                gewonnen_speler_id = ?,
                tips_tijdens_spel = ?
            WHERE spel_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, spelStatus);

                if (huidigeSpelerId == null) {
                    statement.setNull(2, Types.INTEGER);
                } else {
                    statement.setInt(2, huidigeSpelerId);
                }statement.setInt(3, laatsteWorp);
                if (resterendeTimerSeconden > 0) {
                    statement.setInt(4, resterendeTimerSeconden);
                } else {
                    statement.setNull(4, Types.INTEGER);
                }

                if (gewonnenSpelerId == null) {
                    statement.setNull(5, Types.INTEGER);
                } else {
                    statement.setInt(5, gewonnenSpelerId);
                }
                statement.setBoolean(6, tipsTijdensSpel);
                statement.setInt(7, spelId);
                statement.executeUpdate();
            }

        } catch (SQLException e) {
            System.err.println("Spelstatus updaten mislukt");
            System.err.println(e.getMessage());
        }
    }

    /**
     * Haalt alle gepauzeerde spellen op uit de databank.
     *
     * <p>De methode geeft een lijst terug met basisinformatie per spel,
     * zodat deze later in een laadscherm getoond kunnen worden.
     *
     * @return een lijst met gepauzeerde spellen
     */
    public List<GepauzeerdSpel> findPausedGames() {
        List<GepauzeerdSpel> pausedGames = new ArrayList<>();

        String sql = """
                SELECT s.spel_id,
                       s.datum_spel,
                       s.modus_naam,
                       s.bord_grootte,
                       s.moeilijkheid_naam,
                       s.speel_tijd,
                       start.speler_naam AS startSpeler_naam,
                       p1.speler_naam AS speler1_naam,
                       p2.speler_naam AS speler2_naam,
                       info1.totale_score AS speler1_score,
                       info2.totale_score AS speler2_score
                FROM spel s
                JOIN speler start ON start.speler_id = s.start_speler_id
                JOIN speler p1 ON p1.speler_id = (
                    SELECT MIN(ssi.speler_id)
                    FROM speler_spel_info ssi
                    WHERE ssi.spel_id = s.spel_id
                )
                JOIN speler p2 ON p2.speler_id = (
                    SELECT MAX(ssi.speler_id)
                    FROM speler_spel_info ssi
                    WHERE ssi.spel_id = s.spel_id
                )
                JOIN speler_spel_info info1 ON info1.spel_id = s.spel_id AND info1.speler_id = p1.speler_id
                JOIN speler_spel_info info2 ON info2.spel_id = s.spel_id AND info2.speler_id = p2.speler_id
                WHERE s.spel_status = 'GEPAUZEERD'
                ORDER BY s.datum_spel DESC, s.spel_id DESC
                """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return pausedGames;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    GepauzeerdSpel spel = new GepauzeerdSpel(
                            resultSet.getInt("spel_id"),
                            resultSet.getString("speler1_naam"),
                            resultSet.getString("speler2_naam"),
                            resultSet.getString("startSpeler_naam"),
                            resultSet.getString("bord_grootte"),
                            resultSet.getString("modus_naam"),
                            resultSet.getString("moeilijkheid_naam"),
                            resultSet.getInt("speler1_score"),
                            resultSet.getInt("speler2_score"),
                            resultSet.getTime("speel_tijd").toLocalTime(),
                            resultSet.getDate("datum_spel").toLocalDate());

                    pausedGames.add(spel);
                }
            }
        } catch (SQLException e) {
            System.err.println("Gepauzeerde spellen ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return pausedGames;
    }

    public Spel findById(int spelId) {
        String sql = """
            SELECT spel_id,
                   datum_spel,
                   speel_tijd,
                   bord_grootte,
                   moeilijkheid_naam,
                   modus_naam,
                   gewonnen_speler_id,
                   start_speler_id,
                   huidige_speler_id,
                   laatste_worp,
                   resterende_timer_seconden,
                   spel_status,
                   tips_tijdens_spel
            FROM spel
            WHERE spel_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        Spel spel = new Spel();
                        spel.setSpelId(rs.getInt("spel_id"));
                        spel.setDatum(rs.getDate("datum_spel").toLocalDate());
                        spel.setSpelTijd(rs.getTime("speel_tijd").toLocalTime());
                        spel.setBordGrootte(Grootte.valueOf(rs.getString("bord_grootte")));
                        String moeilijkheidNaam = rs.getString("moeilijkheid_naam");
                        if (moeilijkheidNaam != null && !moeilijkheidNaam.equals("SPELER")) {
                            spel.setMoeilijkheid(Moeilijkheidsgraad.valueOf(moeilijkheidNaam));
                        } else {
                            spel.setMoeilijkheid(null);
                        }
                        spel.setModus(Modus.valueOf(rs.getString("modus_naam")));
                        spel.setTipsTijdensSpelActief(rs.getBoolean("tips_tijdens_spel"));
                        return spel;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Spel ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return null;
    }

    public int getStartSpelerId(int spelId) {
        String sql = "SELECT start_speler_id FROM spel WHERE spel_id = ?";

        try (Connection connection = databaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, spelId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("start_speler_id");
                }
            }
        } catch (SQLException e) {
            System.err.println("Startspeler id ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return -1;
    }

    public int getHuidigeSpelerId(int spelId) {
        String sql = "SELECT huidige_speler_id FROM spel WHERE spel_id = ?";

        try (Connection connection = databaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, spelId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("huidige_speler_id");
                }
            }
        } catch (SQLException e) {
            System.err.println("Huidige speler id ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return -1;
    }

    public int getLaatsteWorp(int spelId) {
        String sql = "SELECT laatste_worp FROM spel WHERE spel_id = ?";

        try (Connection connection = databaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, spelId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("laatste_worp");
                }
            }
        } catch (SQLException e) {
            System.err.println("Laatste worp ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return 0;
    }

    public int getResterendeTimerSeconden(int spelId) {
        String sql = "SELECT resterende_timer_seconden FROM spel WHERE spel_id = ?";

        try (Connection connection = databaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, spelId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    int waarde = rs.getInt("resterende_timer_seconden");
                    return rs.wasNull() ? 0 : waarde;
                }
            }
        } catch (SQLException e) {
            System.err.println("Resterende timer ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return 0;
    }
}