package com.kdg.sahkku.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public Connection getConnection() {
        DriverManager.setLoginTimeout(1);

        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://10.134.177.63:5432/game?connectTimeout=1&socketTimeout=1",
                    "game",
                    "7sur7"
            );
        } catch (SQLException e) {
            System.err.println("Verbinding met een databank is NIET gelukt");
            System.err.println(e.getMessage());
            return null;
        }
    }


    public boolean isDatabaseBeschikbaar() {
        try (Connection connection = getConnection()) {
            boolean beschikbaar = connection != null;
            if (beschikbaar) {
                System.out.println("Verbinding met een databank is gelukt!");
            }
            return beschikbaar;
        } catch (SQLException e) {
            System.err.println("Sluiten van databankconnectie mislukt.");
            System.err.println(e.getMessage());
            return false;
        }
    }

}
