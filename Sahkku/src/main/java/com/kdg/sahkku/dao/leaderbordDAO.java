package com.kdg.sahkku.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class leaderbordDAO {
    private final DatabaseConnection databaseConnection;

    public leaderbordDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public ResultSet getLeaderbordData() {
        String sql = "SELECT\n" +
                "     speler.speler_naam AS Naam,\n" +
                "    (SELECT COUNT(DISTINCT(beurt.spel_id)) FROM beurt WHERE speler_id = speler.speler_id) AS GamesPlayed,\n" +
                "    (SELECT SUM(speler_spel_info.totale_score) FROM speler_spel_info where speler_id = speler.speler_id) AS TotalScore,\n" +
                "    (SELECT COUNT(spel.gewonnen_speler_id) FROM spel WHERE gewonnen_speler_id = speler.speler_id) AS GamesWon,\n" +
                "    (SELECT SUM(spel.speel_tijd) FROM spel INNER JOIN beurt ON spel.spel_id = beurt.spel_id AND beurt.speler_id = speler.speler_id) AS TotalTimePlayed,\n" +
                "    (SELECT AVG(Turns) FROM (SELECT COUNT(*) AS Turns FROM beurt WHERE speler_id = speler.speler_id GROUP BY beurt.speler_id, spel_id) AS beurten) AS AverageTurns,\n" +
                "    (SELECT AVG(TimeTurn) FROM (SELECT beurt.beurt_tijd AS TimeTurn FROM beurt WHERE beurt.speler_id = speler.speler_id) AS beurtTijd) AS AverageTimePerTurn\n" +
                "FROM speler";

        try {
            PreparedStatement statement = databaseConnection.getConnection().prepareStatement(sql);
            return statement.executeQuery();
        } catch (SQLException e) {
            System.out.println("Fout met ophalen leaderbord: " + e.getMessage());
            return null;
        }
    }
}
