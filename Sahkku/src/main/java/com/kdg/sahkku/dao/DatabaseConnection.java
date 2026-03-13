package com.kdg.sahkku.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public Connection getConnection() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(
                    "jdbc:postgresql://10.134.177.63:5432/game",
                    "game",
                    "7sur7"
            );
            System.out.println("Verbinding met een databank is gelukt!");
        } catch (SQLException e) {
            System.err.println("Verbinding met een databank is NIET gelukt");
            System.err.println(e.getMessage());
        }

        return connection;
    }

}
