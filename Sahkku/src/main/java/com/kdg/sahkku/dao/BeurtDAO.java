package com.kdg.sahkku.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;

public class BeurtDAO {
    private final DatabaseConnection databaseConnection;

    public BeurtDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(int spelId, int spelerId, int beurtTijdSeconden, int beurtScore) {
        String sql = """
                INSERT INTO beurt (spel_id, speler_id, beurt_tijd, beurt_score)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);
                statement.setInt(2, spelerId);
                statement.setTime(3, Time.valueOf(LocalTime.ofSecondOfDay(beurtTijdSeconden)));
                statement.setInt(4, beurtScore);
                statement.executeUpdate();
            }

        } catch (SQLException e) {
            System.err.println("Beurt opslaan mislukt");
            System.err.println(e.getMessage());
        }
    }
}