package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Grootte;
import com.kdg.sahkku.model.Spel;

import java.sql.*;

public class SpelDAO {
    private final DatabaseConnection databaseConnection;

    public SpelDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Spel spel) {
        String sql = "INSERT INTO spel (speel_tijd, datum_spel, bord_grootte ,moeilijkheid_naam, modus_naam, gewonnen_speler_id, start_speler_id) VALUES (?,?,?,?,?,?,?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setTime(1, Time.valueOf(spel.getSpeelTijd()));
                statement.setDate(2, Date.valueOf(spel.getDatum()));
                statement.setInt(3, spel.getBordGrootte().ordinal());
                statement.setInt(4, spel.getMoeilijkheid().ordinal());
                statement.setInt(5, spel.getModus().ordinal());
                statement.setInt(6, spel.getGewonnenSpeler().getSpelerId());
                statement.setInt(7, spel.getStartSpeler().getSpelerId());

                statement.executeUpdate();

                ResultSet resultSet = statement.getGeneratedKeys();
                if (resultSet.next()){
                    spel.setSpelId(resultSet.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
