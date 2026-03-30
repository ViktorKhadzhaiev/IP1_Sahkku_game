package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Speler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SpelerDAO {
    private final DatabaseConnection databaseConnection;

    public SpelerDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Speler speler) {
        String sql = "INSERT INTO speler (speler_naam, type_speler) VALUES (?, ?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, speler.getSpelerNaam());
//                statement.setString(2, speler.getSpelerGender().name());
                statement.setString(2, speler.getSpelerType().name());

                statement.executeUpdate();

                ResultSet resultSet = statement.getGeneratedKeys();
                if (resultSet.next()){
                    speler.setSpelerId(resultSet.getInt(1));
                }
                System.out.println("Speler opgeslagen: " + speler.getSpelerNaam());
            }

        } catch (SQLException e) {
            System.err.println("Speler opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }

    public boolean controleerUniekeNamen(String spelerNaam) {
        String sql = "SELECT 1 FROM speler WHERE speler_naam = ?";

        try (
                Connection connection = databaseConnection.getConnection()
        ) {
            if (connection == null) {
                System.err.println("Geen databankconnectie.");
                return false;
            }

            try (
                    PreparedStatement statement = connection.prepareStatement(sql)
            ) {
                statement.setString(1, spelerNaam);

                try (ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            }

        } catch (SQLException e) {
            System.err.println("Controleren van spelernaam mislukt.");
            System.err.println(e.getMessage());
            return false;
        }
    }

}
