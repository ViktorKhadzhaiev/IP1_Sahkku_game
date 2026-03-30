package com.kdg.sahkku.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public Connection getConnection() {
        Connection connection = null;
        DriverManager.setLoginTimeout(1);

        try {
            connection = DriverManager.getConnection(
                    "jdbc:postgresql://10.134.177.63:5432/game?connectTimeout=1&socketTimeout=1",
                    "game",
                    "7sur7"
            );
            System.out.println("Verbinding met een databank is gelukt!");
            InitDatabaseDAO initDatabaseDAO = new InitDatabaseDAO();
            initDatabaseDAO.initializeDatabase(connection);
        } catch (SQLException e) {
            System.err.println("Verbinding met een databank is NIET gelukt");
            System.err.println(e.getMessage());
        }

        return connection;
    }

    public boolean isDatabaseBeschikbaar() {
        Connection connection = null;

        try {
            connection = getConnection();
            return connection !=null;
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.err.println("Sluiten van databankconnectie mislukt.");
                    System.out.println(e.getMessage());
                }
            }
        }
    }

}
