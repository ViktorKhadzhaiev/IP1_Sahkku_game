package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Speler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SpelerDAO {
    private final DatabaseConnection databaseConnection;

    public SpelerDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Speler speler) {
        String sql = "INSERT INTO speler (speler_naam) VALUES (?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, speler.getSpelerNaam());
                statement.executeUpdate();
                System.out.println("Speler opgeslagen: " + speler.getSpelerNaam());

            }
        } catch (SQLException e) {
            System.err.println("Speler opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }

    public List<String> findAllSpelerNamen() {
        List<String> spelerNamen = new ArrayList<>();

        String sql = "SELECT speler_naam FROM speler ORDER BY speler_naam";

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                spelerNamen.add(resultSet.getString("speler_naam"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Fout bij ophalen van spelersnamen.", e);
        }

        return spelerNamen;
    }

}
