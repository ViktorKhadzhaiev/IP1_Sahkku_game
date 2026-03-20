package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Speler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SpelerDAO {
    private final DatabaseConnection databaseConnection;

    public SpelerDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Speler speler) {
        String sql = "INSERT INTO speler (speler_naam, speler_gender, type_speler) VALUES (?, ?, ?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, speler.getSpelerNaam());
                statement.setString(2, speler.getSpelerGender().name());
                statement.setString(3, speler.getSpelerType().name());

                statement.executeUpdate();

                System.out.println("Speler opgeslagen: " + speler.getSpelerNaam());
            }

        } catch (SQLException e) {
            System.err.println("Speler opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }

}
