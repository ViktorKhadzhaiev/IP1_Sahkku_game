package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Speler;
import com.kdg.sahkku.model.SpelerType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpelerDAO {
    private final DatabaseConnection databaseConnection;

    public SpelerDAO() {
        this.databaseConnection = new DatabaseConnection();
    }
    public Speler create(Speler speler) {
        String sql = "INSERT INTO speler (speler_naam, type_speler) VALUES (?, ?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, speler.getSpelerNaam());
                statement.setString(2, speler.getSpelerType().name());
                statement.executeUpdate();

                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (keys.next()) {
                        speler.setSpelerId(keys.getInt(1));
                    }
                }

                System.out.println("Speler opgeslagen: " + speler.getSpelerNaam());
                return speler;
            }
        } catch (SQLException e) {
            System.err.println("Speler opslaan mislukt");
            System.err.println(e.getMessage());
            return null;
        }
    }

    public Speler findByNaam(String spelerNaam) {
        String sql = "SELECT speler_id, speler_naam, type_speler FROM speler WHERE speler_naam = ?";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, spelerNaam);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        Speler speler = new Speler(resultSet.getString("speler_naam"));
                        speler.setSpelerId(resultSet.getInt("speler_id"));
                        speler.setSpelerType(SpelerType.valueOf(resultSet.getString("type_speler").toUpperCase()));
                        return speler;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Speler zoeken mislukt");
            System.err.println(e.getMessage());
        }

        return null;
    }

    public Speler findOrCreate(String spelerNaam, SpelerType spelerType) {
        Speler bestaandeSpeler = findByNaam(spelerNaam);

        if (bestaandeSpeler != null) {
            return bestaandeSpeler;
        }

        Speler nieuweSpeler = new Speler(spelerNaam);
        nieuweSpeler.setSpelerType(spelerType);

        return create(nieuweSpeler);
    }

    public List<String> findAllSpelerNamen() { //statistieken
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

    public Speler findById(int spelerId) {
        String sql = "SELECT speler_id, speler_naam, type_speler FROM speler WHERE speler_id = ?";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return null;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelerId);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        Speler speler = new Speler(resultSet.getString("speler_naam"));
                        speler.setSpelerId(resultSet.getInt("speler_id"));
                        speler.setSpelerType(SpelerType.valueOf(resultSet.getString("type_speler")));
                        return speler;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Speler zoeken op id mislukt");
            System.err.println(e.getMessage());
        }

        return null;
    }
}