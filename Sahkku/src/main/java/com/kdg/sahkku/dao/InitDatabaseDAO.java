package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class InitDatabaseDAO {
    private final DatabaseConnection databaseConnection;
    private final List<Speler> spelers = new ArrayList<>();
    private final List<Spel> spellen = new ArrayList<>();
    public InitDatabaseDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void initializeDatabase() {
        try {
            if (databaseIsEmpty()) {
                System.out.println("Insert Spelers");
                insertSpelerData();
                System.out.println("Insert Spellen");
                insertSpellen();
                System.out.println("Insert Pionnen");
                insertPionnen();
                System.out.println("Insert SpelerInfo");
                insertSpelerInfo();
                System.out.println("Insert Beurten");
                insertBeurten();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void insertSpelerData() {
        SpelerDAO spelerDAO = new SpelerDAO();
        Speler speler = new Speler("Viktor");
        speler.setSpelerType(SpelerType.MENS);
        spelerDAO.create(speler);
        spelers.add(speler);

        speler = new Speler("Britt");
        speler.setSpelerType(SpelerType.MENS);
        spelerDAO.create(speler);
        spelers.add(speler);

        speler = new Speler("Louis");
        speler.setSpelerType(SpelerType.MENS);
        spelerDAO.create(speler);
        spelers.add(speler);

        speler = new Speler("Lise");
        speler.setSpelerType(SpelerType.MENS);
        spelerDAO.create(speler);
        spelers.add(speler);

        speler = new Speler("Computer");
        speler.setSpelerType(SpelerType.COMPUTER);
        spelerDAO.create(speler);
        spelers.add(speler);
    }

    private void insertSpellen() {
        SpelDAO spelDAO = new SpelDAO();

        Spel spel = new Spel(spelers.get(0), LocalDate.of(2026, 3, 30), Modus.VEROVERING, Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(19, 1, 11));
        spel.setGewonnenSpeler(spelers.get(0));
        spel.setHuidigeSpeler(spelers.get(2));
        spelDAO.create(spel, 4, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(2).getSpelerId(), 4, 0, spelers.get(0).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(1), LocalDate.of(2026, 3, 25), Modus.VEROVERING, Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(20, 0, 5));
        spel.setGewonnenSpeler(spelers.get(3));
        spel.setHuidigeSpeler(spelers.get(3));
        spelDAO.create(spel, 3, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(3).getSpelerId(), 3, 0, spelers.get(3).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(0), LocalDate.of(2026, 3, 22), Modus.VEROVERING, Grootte.KLEIN, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(14, 37, 45));
        spel.setGewonnenSpeler(spelers.get(2));
        spel.setHuidigeSpeler(spelers.get(2));
        spelDAO.create(spel, 2, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(2).getSpelerId(), 2, 0, spelers.get(2).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(3), LocalDate.of(2026, 3, 20), Modus.VEROVERING, Grootte.KLEIN, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(18, 15, 27));
        spel.setGewonnenSpeler(spelers.get(2));
        spel.setHuidigeSpeler(spelers.get(2));
        spelDAO.create(spel, 5, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(2).getSpelerId(), 5, 0, spelers.get(2).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(2), LocalDate.of(2026, 3, 31), Modus.VEROVERING, Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(10, 50, 52));
        spel.setGewonnenSpeler(spelers.get(0));
        spel.setHuidigeSpeler(spelers.get(0));
        spelDAO.create(spel, 6, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(0).getSpelerId(), 6, 0, spelers.get(0).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(3), LocalDate.of(2026, 3, 21), Modus.VEROVERING, Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(21, 53, 25));
        spel.setGewonnenSpeler(spelers.get(1));
        spel.setHuidigeSpeler(spelers.get(1));
        spelDAO.create(spel, 1, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(1).getSpelerId(), 1, 0, spelers.get(1).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(4), LocalDate.of(2026, 3, 23), Modus.KINGS_QUEST, Grootte.NORMAAL, Moeilijkheidsgraad.MAKKELIJK);
        spel.setSpelTijd(LocalTime.of(22, 30, 43));
        spel.setGewonnenSpeler(spelers.get(1));
        spel.setHuidigeSpeler(spelers.get(1));
        spelDAO.create(spel, 2, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(1).getSpelerId(), 2, 0, spelers.get(1).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(0), LocalDate.of(2026, 3, 26), Modus.KINGS_QUEST, Grootte.GROOT, Moeilijkheidsgraad.NORMAAL);
        spel.setSpelTijd(LocalTime.of(13, 1, 49));
        spel.setGewonnenSpeler(spelers.get(4));
        spel.setHuidigeSpeler(spelers.get(4));
        spelDAO.create(spel, 4, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(4).getSpelerId(), 4, 0, spelers.get(4).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(3), LocalDate.of(2026, 3, 25), Modus.KINGS_QUEST, Grootte.NORMAAL, Moeilijkheidsgraad.MOEILIJK);
        spel.setSpelTijd(LocalTime.of(21, 26, 19));
        spel.setGewonnenSpeler(spelers.get(4));
        spel.setHuidigeSpeler(spelers.get(4));
        spelDAO.create(spel, 3, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(4).getSpelerId(), 3, 0, spelers.get(4).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(4), LocalDate.of(2026, 3, 23), Modus.KINGS_QUEST, Grootte.NORMAAL, Moeilijkheidsgraad.NORMAAL);
        spel.setSpelTijd(LocalTime.of(9, 2, 32));
        spel.setGewonnenSpeler(spelers.get(1));
        spel.setHuidigeSpeler(spelers.get(1));
        spelDAO.create(spel, 1, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(1).getSpelerId(), 1, 0, spelers.get(1).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(4), LocalDate.of(2026, 3, 30), Modus.KINGS_QUEST, Grootte.KLEIN, Moeilijkheidsgraad.MOEILIJK);
        spel.setSpelTijd(LocalTime.of(8, 45, 32));
        spel.setGewonnenSpeler(spelers.get(2));
        spel.setHuidigeSpeler(spelers.get(2));
        spelDAO.create(spel, 6, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(2).getSpelerId(), 6, 0, spelers.get(2).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(1), LocalDate.of(2026, 3, 21), Modus.TIME_RUN, Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(7, 52, 33));
        spel.setGewonnenSpeler(spelers.get(3));
        spel.setHuidigeSpeler(spelers.get(3));
        spelDAO.create(spel, 5, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(3).getSpelerId(), 5, 0, spelers.get(3).getSpelerId(), true);
        spellen.add(spel);

        spel = new Spel(spelers.get(2), LocalDate.of(2026, 3, 21), Modus.TIME_RUN, Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpelTijd(LocalTime.of(14, 38, 34));
        spel.setGewonnenSpeler(spelers.get(0));
        spel.setHuidigeSpeler(spelers.get(0));
        spelDAO.create(spel, 4, 0);
        spelDAO.updateSpelStatus(spel.getSpelId(), "VOLTOOID", spelers.get(0).getSpelerId(), 4, 0, spelers.get(0).getSpelerId(), true);
        spellen.add(spel);
    }

    private void insertPionnen() throws SQLException {
        insertPionData(spellen.get(0).getSpelId(), spelers.get(0).getSpelerId(), 0, PionType.KONING, "W", Gender.MANNEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(0).getSpelId(), spelers.get(0).getSpelerId(), 1, PionType.SOLDAAT, "W", Gender.MANNEN, 1, 1, 0, true, false, false);
        insertPionData(spellen.get(0).getSpelId(), spelers.get(0).getSpelerId(), 2, PionType.SOLDAAT, "W", Gender.MANNEN, 1, 2, 0, true, false, false);

        insertPionData(spellen.get(0).getSpelId(), spelers.get(2).getSpelerId(), 0, PionType.KONING, "O", Gender.VROUWEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(0).getSpelId(), spelers.get(2).getSpelerId(), 1, PionType.SOLDAAT, "O", Gender.VROUWEN, 3, 9, 0, true, false, false);
        insertPionData(spellen.get(0).getSpelId(), spelers.get(2).getSpelerId(), 2, PionType.SOLDAAT, "O", Gender.VROUWEN, 3, 8, 0, true, false, false);

        insertPionData(spellen.get(1).getSpelId(), spelers.get(1).getSpelerId(), 0, PionType.KONING, "W", Gender.VROUWEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(1).getSpelId(), spelers.get(1).getSpelerId(), 1, PionType.SOLDAAT, "W", Gender.VROUWEN, 1, 1, 0, true, false, false);

        insertPionData(spellen.get(1).getSpelId(), spelers.get(3).getSpelerId(), 0, PionType.KONING, "O", Gender.MANNEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(1).getSpelId(), spelers.get(3).getSpelerId(), 1, PionType.SOLDAAT, "O", Gender.MANNEN, 3, 9, 0, true, false, false);

        insertPionData(spellen.get(6).getSpelId(), spelers.get(4).getSpelerId(), 0, PionType.KONING, "W", Gender.MANNEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(6).getSpelId(), spelers.get(4).getSpelerId(), 1, PionType.SOLDAAT, "W", Gender.MANNEN, 1, 1, 0, true, false, false);

        insertPionData(spellen.get(6).getSpelId(), spelers.get(1).getSpelerId(), 0, PionType.KONING, "O", Gender.VROUWEN, null, null, 0, true, false, true);
        insertPionData(spellen.get(6).getSpelId(), spelers.get(1).getSpelerId(), 1, PionType.SOLDAAT, "O", Gender.VROUWEN, 3, 9, 0, true, false, false);
    }

    private void insertPionData(Integer spelId, Integer spelerId, Integer pionIndex, PionType pionType, String looprichting,
                                Gender gender, Integer bordRij, Integer bordKolom, Integer positieOpPad,
                                Boolean isactief, Boolean isUitSpel, Boolean bestuurtKoning) throws SQLException {
        String sql = """
                INSERT INTO spel_pion(
                    spel_id, speler_id, pion_index, pion_type, looprichting_pion, gender_pion,
                    bord_rij, bord_kolom, positie_op_pad, is_actief, is_uit_spel, bestuurt_koning
                ) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)
                """;

        try (PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, spelId);
            statement.setInt(2, spelerId);
            statement.setInt(3, pionIndex);
            statement.setString(4, pionType.name());
            statement.setString(5, looprichting);
            statement.setString(6, gender.name());

            if (bordRij != null) {
                statement.setInt(7, bordRij);
            } else {
                statement.setNull(7, Types.INTEGER);
            }

            if (bordKolom != null) {
                statement.setInt(8, bordKolom);
            } else {
                statement.setNull(8, Types.INTEGER);
            }

            if (positieOpPad != null) {
                statement.setInt(9, positieOpPad);
            } else {
                statement.setNull(9, Types.INTEGER);
            }

            statement.setBoolean(10, isactief);
            statement.setBoolean(11, isUitSpel);
            statement.setBoolean(12, bestuurtKoning);

            statement.executeUpdate();
        }
    }

    private void insertSpelerInfo() throws SQLException {
        insertSpelerInfoData(spelers.get(0).getSpelerId(), spellen.get(0).getSpelId(), Gender.MANNEN, 170, Time.valueOf(LocalTime.of(0, 16, 30)));
        insertSpelerInfoData(spelers.get(2).getSpelerId(), spellen.get(0).getSpelId(), Gender.VROUWEN, 100, Time.valueOf(LocalTime.of(0, 13, 41)));
        insertSpelerInfoData(spelers.get(1).getSpelerId(), spellen.get(11).getSpelId(), Gender.VROUWEN, 90, Time.valueOf(LocalTime.of(0, 12, 30)));
        insertSpelerInfoData(spelers.get(3).getSpelerId(), spellen.get(11).getSpelId(), Gender.MANNEN, 200, Time.valueOf(LocalTime.of(0, 17, 30)));
    }

    private void insertSpelerInfoData(Integer spelerId, Integer spelId, Gender gender, Integer totaalScore, Time totaalTijd) throws SQLException {
        String sql = "INSERT INTO speler_spel_info(speler_id, spel_id, speler_gender, totale_score, totaal_tijd) VALUES (?,?,?,?,?)";

        try (PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, spelerId);
            statement.setInt(2, spelId);
            statement.setString(3, gender.name());
            statement.setInt(4, totaalScore);
            statement.setTime(5, totaalTijd);

            statement.executeUpdate();
        }
    }

    private void insertBeurten() throws SQLException {
        insertBeurtData(spellen.get(0).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(0).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 0, 30)), 0);
        insertBeurtData(spellen.get(0).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 1, 16)), 10);
        insertBeurtData(spellen.get(0).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 0)), 20);

        insertBeurtData(spellen.get(11).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 0, 25)), 0);
        insertBeurtData(spellen.get(11).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 1, 30)), 20);
        insertBeurtData(spellen.get(11).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);
        insertBeurtData(spellen.get(11).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 30)), 20);

        insertBeurtData(spellen.get(1).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 1, 50)), 20);
        insertBeurtData(spellen.get(1).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 0, 10)), 20);

        insertBeurtData(spellen.get(2).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);
        insertBeurtData(spellen.get(2).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(3).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);
        insertBeurtData(spellen.get(3).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(4).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(4).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(5).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);
        insertBeurtData(spellen.get(5).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(6).getSpelId(), spelers.get(4).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(6).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(7).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(7).getSpelId(), spelers.get(4).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(8).getSpelId(), spelers.get(3).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(8).getSpelId(), spelers.get(4).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(9).getSpelId(), spelers.get(4).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(9).getSpelId(), spelers.get(1).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);

        insertBeurtData(spellen.get(10).getSpelId(), spelers.get(4).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(10).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);

        insertBeurtData(spellen.get(12).getSpelId(), spelers.get(2).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 20);
        insertBeurtData(spellen.get(12).getSpelId(), spelers.get(0).getSpelerId(), Time.valueOf(LocalTime.of(0, 2, 10)), 0);
    }

    private void insertBeurtData(Integer spelId, Integer spelerId, Time beurtTijd, Integer beurtScore) throws SQLException {
        String sql = "INSERT INTO beurt(spel_id, speler_id, beurt_tijd, beurt_score) VALUES (?,?,?,?)";

        try (PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, spelId);
            statement.setInt(2, spelerId);
            statement.setTime(3, beurtTijd);
            statement.setInt(4, beurtScore);

            statement.executeUpdate();
        }
    }

    private boolean databaseIsEmpty() throws SQLException {
        String sql = "SELECT COUNT(speler_id) FROM speler";

        try (Connection connection = databaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            resultSet.next();
            Integer count = resultSet.getInt(1);
            System.out.println("Databank is niet leeg. Aantal rijen gevonden in Speler: " + count);
            return count == 0;
        }
    }
}