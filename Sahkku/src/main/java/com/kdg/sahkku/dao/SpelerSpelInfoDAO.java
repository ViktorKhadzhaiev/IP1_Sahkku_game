package com.kdg.sahkku.dao;

import java.sql.*;
import java.time.LocalTime;

public class SpelerSpelInfoDAO {
    private final DatabaseConnection databaseConnection;

    public SpelerSpelInfoDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(int spelId,
                       int spelerId,
                       String spelerGender,
                       int totaleScore,
                       int totaalTijd) {

        String sql = """
                INSERT INTO speler_spel_info
                (spel_id, speler_id, speler_gender, totale_score, totaal_tijd)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                statement.setInt(2, spelerId);
                statement.setString(3, spelerGender);
                statement.setInt(4, totaleScore);
                statement.setTime(5, Time.valueOf(naarLocalTime(totaalTijd)));

                statement.executeUpdate();
            }

        } catch (SQLException e) {
            System.err.println("Speler_spel_info opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }

    private LocalTime naarLocalTime(int totaalSeconden) {
        int uren = totaalSeconden / 3600;
        int minuten = (totaalSeconden % 3600) / 60;
        int seconden = totaalSeconden % 60;

        uren = uren % 24;

        return LocalTime.of(uren, minuten, seconden);
    }

    public void update(int spelId,
                       int spelerId,
                       int totaleScore,
                       int totaalTijd) {

        String sql = """
            UPDATE speler_spel_info
            SET totale_score = ?,
                totaal_tijd = ?
            WHERE spel_id = ? AND speler_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, totaleScore);
                statement.setTime(2, java.sql.Time.valueOf(java.time.LocalTime.ofSecondOfDay(totaalTijd)));
                statement.setInt(3, spelId);
                statement.setInt(4, spelerId);

                statement.executeUpdate();
            }

        } catch (SQLException e) {
            System.err.println("Speler_spel_info updaten mislukt");
            System.err.println(e.getMessage());
        }
    }

    public Integer findTotaleScore(int spelId, int spelerId) {
        String sql = """
            SELECT totale_score
            FROM speler_spel_info
            WHERE spel_id = ? AND speler_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                statement.setInt(2, spelerId);

                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("totale_score");
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Totale score ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return null;
    }

    public void update(int spelId,
                       int spelerId,
                       String spelerGender,
                       int totaleScore,
                       int totaalTijd) {String sql = """
            UPDATE speler_spel_info
            SET speler_gender = ?,
                totale_score = ?,
                totaal_tijd = ?
            WHERE spel_id = ? AND speler_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, spelerGender);
                statement.setInt(2, totaleScore);
                statement.setTime(3, java.sql.Time.valueOf(java.time.LocalTime.ofSecondOfDay(totaalTijd)));
                statement.setInt(4, spelId);
                statement.setInt(5, spelerId);

                statement.executeUpdate();
            }

        } catch (SQLException e) {
            System.err.println("Speler_spel_info updaten mislukt");
            System.err.println(e.getMessage());
        }
    }

    public String[] findBySpelIdEnSpelerId(int spelId, int spelerId) {
        String sql = """
            SELECT speler_gender, totale_score, totaal_tijd
            FROM speler_spel_info
            WHERE spel_id = ? AND speler_id = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                statement.setInt(2, spelerId);

                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        String[] resultaat = new String[3];
                        resultaat[0] = rs.getString("speler_gender");
                        resultaat[1] = String.valueOf(rs.getInt("totale_score"));

                        Time tijd = rs.getTime("totaal_tijd");
                        if (tijd != null) {
                            resultaat[2] = String.valueOf(tijd.toLocalTime().toSecondOfDay());
                        } else {
                            resultaat[2] = "0";
                        }

                        return resultaat;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Speler_spel_info ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return null;
    }

    public int findSpelerIdBySpelIdEnGender(int spelId, String spelerGender) {
        String sql = """
            SELECT speler_id
            FROM speler_spel_info
            WHERE spel_id = ? AND speler_gender = ?
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                return -1;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                statement.setString(2, spelerGender);

                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("speler_id");
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Speler id op basis van speler_gender ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return -1;
    }
}