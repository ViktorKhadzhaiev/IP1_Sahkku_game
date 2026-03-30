package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InitDatabaseDAO {
    private final DatabaseConnection databaseConnection;
    private List<Speler> spelers = new ArrayList<>();
    private List<Spel> spellen = new ArrayList<>();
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

    private void insertSpelerData() throws SQLException {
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
        speler.setSpelerType(SpelerType.MENS);
        spelerDAO.create(speler);
        spelers.add(speler);
    }


    private void insertSpellen() throws SQLException {
        SpelDAO spelDAO = new SpelDAO();
        Spel spel = new Spel(spelers.get(0), new Date(2026,03,30).toLocalDate(),Modus.VEROVERING,Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(0,30,11).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(0));
        spelDAO.create(spel);
        spellen.add(spel) ;

        spel = new Spel(spelers.get(1),new Date(2026,03,25).toLocalDate(),Modus.VEROVERING,Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(00,20,50).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(3));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(0),new Date(2026,03,22).toLocalDate(),Modus.VEROVERING,Grootte.KLEIN, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(00,10,15).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(2));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(3),new Date(2026,03,20).toLocalDate(),Modus.VEROVERING,Grootte.KLEIN, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(00,15,40).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(2));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(2),new Date(2026,03,31).toLocalDate(),Modus.VEROVERING,Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(01,05,20).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(0));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(3),new Date(2026,03,21).toLocalDate(),Modus.VEROVERING,Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(01,02,55).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(1));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(4),new Date(2026,03,23).toLocalDate(),Modus.KINGS_QUEST,Grootte.NORMAAL, Moeilijkheidsgraad.MAKKELIJK);
        spel.setSpeelTijd(new Time(00,30,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(1));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(0),new Date(2026,03,26).toLocalDate(),Modus.KINGS_QUEST,Grootte.GROOT, Moeilijkheidsgraad.NORMAAL);
        spel.setSpeelTijd(new Time(00,50,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(4));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(3),new Date(2026,03,25).toLocalDate(),Modus.KINGS_QUEST,Grootte.NORMAAL, Moeilijkheidsgraad.MOEILIJK);
        spel.setSpeelTijd(new Time(0,30,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(4));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(4),new Date(2026,03,23).toLocalDate(),Modus.KINGS_QUEST,Grootte.NORMAAL, Moeilijkheidsgraad.NORMAAL);
        spel.setSpeelTijd(new Time(0,30,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(1));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(4),new Date(2026,03,30).toLocalDate(),Modus.KINGS_QUEST,Grootte.KLEIN, Moeilijkheidsgraad.MOEILIJK);
        spel.setSpeelTijd(new Time(0,15,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(2));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(1),new Date(2026,03,21).toLocalDate(),Modus.TIME_RUN,Grootte.NORMAAL, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(0,30,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(3));
        spelDAO.create(spel);
        spellen.add(spel);

        spel = new Spel(spelers.get(2),new Date(2026,03,21).toLocalDate(),Modus.TIME_RUN,Grootte.GROOT, Moeilijkheidsgraad.SPELER);
        spel.setSpeelTijd(new Time(0,50,00).toLocalTime());
        spel.setGewonnenSpeler(spelers.get(0));
        spelDAO.create(spel);
        spellen.add(spel);
    }

    private void insertPionnen() throws SQLException {
        insertPionData(spelers.get(0).getSpelerId(),PionType.SOLDAAT, 'W', Gender.MANNEN, 1, 1, true);
        insertPionData(spelers.get(2).getSpelerId(),PionType.SOLDAAT, 'O', Gender.VROUWEN, 3, 9, true);
        insertPionData(spelers.get(1).getSpelerId(),PionType.SOLDAAT, 'O', Gender.VROUWEN, 3, 9, true);
        insertPionData(spelers.get(3).getSpelerId(),PionType.SOLDAAT, 'W', Gender.MANNEN, 1, 1, true);
        insertPionData(spelers.get(4).getSpelerId(),PionType.SOLDAAT, 'O', Gender.VROUWEN, 3, 9, false);
    }

    private void insertPionData(Integer spelerId, PionType pionType, Character looprichting, Gender gender, Integer bordRij, Integer bordKolom, Boolean isactief) throws SQLException {
        String sql = "INSERT INTO spel(speler_id, pion_type, looprichting_pion, gender_pion, bord_rij, bord_kolom, is_actief) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql);
        statement.setInt(1, spelerId);
        statement.setInt(2,pionType.ordinal());
        statement.setString(3, looprichting.toString());
        statement.setInt(4, gender.ordinal());
        statement.setInt(5, bordRij);
        statement.setInt(6, bordKolom);
        statement.setBoolean(7, isactief);

        statement.executeUpdate();
    }

    private void insertSpelerInfo() throws SQLException {
        insertSpelerInfoData(0, spellen.get(0).getSpelId(), Gender.MANNEN, 170, new Time(00,16,30 ));
        insertSpelerInfoData(2, spellen.get(0).getSpelId(), Gender.VROUWEN, 100, new Time(00,13,41 ));
        insertSpelerInfoData(1, spellen.get(11).getSpelId(), Gender.VROUWEN, 90, new Time(00,12,30 ));
        insertSpelerInfoData(3, spellen.get(11).getSpelId(), Gender.MANNEN, 200, new Time(00,17,30 ));
    }

    private void insertSpelerInfoData(Integer spelerId, Integer spelId, Gender gender, Integer totaalScore, Time totaalTijd) throws SQLException {
        String sql = "INSERT INTO spel(speler_id, spel_id, speler_gender, totale_score, totaal_tijd) VALUES (?,?,?,?,?)";
        PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql);
        statement.setInt(1, spelerId);
        statement.setInt(2,spelId);
        statement.setInt(3, gender.ordinal());
        statement.setInt(4, totaalScore);
        statement.setTime(5, totaalTijd);

        statement.executeUpdate();
    }

    private void insertBeurten() throws SQLException {
        insertBeurtData(spellen.get(0).getSpelId(), 0, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(0).getSpelId(), 2, new Time(00, 00, 30), 0, 0);
        insertBeurtData(spellen.get(0).getSpelId(), 0, new Time(00, 01, 16), 1, 10);
        insertBeurtData(spellen.get(0).getSpelId(), 2, new Time(00, 02, 00), 2, 20);
        insertBeurtData(spellen.get(11).getSpelId(), 1, new Time(00, 00, 25), 0, 0);
        insertBeurtData(spellen.get(11).getSpelId(), 3, new Time(00, 01, 30), 3, 20);
        insertBeurtData(spellen.get(11).getSpelId(), 1, new Time(00, 02, 10), 0, 0);
        insertBeurtData(spellen.get(11).getSpelId(), 3, new Time(00, 02, 30), 3, 20);
        insertBeurtData(spellen.get(1).getSpelId(), 1, new Time(00, 01, 50), 3, 20);
        insertBeurtData(spellen.get(1).getSpelId(), 3, new Time(00, 00, 10), 3, 20);
        insertBeurtData(spellen.get(2).getSpelId(), 0, new Time(00, 02, 10), 0, 0);
        insertBeurtData(spellen.get(2).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(2).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(3).getSpelId(), 3, new Time(00, 02, 10), 0, 0);
        insertBeurtData(spellen.get(3).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(4).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(4).getSpelId(), 0, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(5).getSpelId(), 3, new Time(00, 02, 10), 0, 0);
        insertBeurtData(spellen.get(5).getSpelId(), 1, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(6).getSpelId(), 4, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(6).getSpelId(), 1, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(7).getSpelId(), 0, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(7).getSpelId(), 4, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(8).getSpelId(), 3, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(8).getSpelId(), 4, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(9).getSpelId(), 4, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(9).getSpelId(), 1, new Time(00, 02, 10), 0, 0);
        insertBeurtData(spellen.get(10).getSpelId(), 4, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(10).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(12).getSpelId(), 2, new Time(00, 02, 10), 3, 20);
        insertBeurtData(spellen.get(12).getSpelId(), 0, new Time(00, 02, 10), 0, 0);
    }

    private void insertBeurtData(Integer spelId, Integer spelerId, Time beurtTijd, Integer verplaatsing, Integer beurtScore) throws SQLException {
        String sql = "INSERT INTO spel(spel_id, speler_id, beurt_tijd, verplaatsing, beurt_score) VALUES (?,?,?,?,?)";
        PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql);
        statement.setInt(1, spelId);
        statement.setInt(2,spelerId);
        statement.setTime(3, beurtTijd);
        statement.setInt(4, verplaatsing);
        statement.setInt(5, beurtScore);

        statement.executeUpdate();
    }

    private boolean databaseIsEmpty() throws SQLException {
        String sql = "SELECT COUNT(speler_id) FROM SPELER";
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            connection = databaseConnection.getConnection();
            statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();
            resultSet.next();
            Integer count =  resultSet.getInt(1);
            System.out.println("Aantal rijen gevonden in Speler: " + count);
            return count == 0;
        } finally {
            statement.close();
        }
    }
}
