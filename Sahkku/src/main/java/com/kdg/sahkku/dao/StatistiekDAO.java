package com.kdg.sahkku.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatistiekDAO {
    private final DatabaseConnection databaseConnection;

    public StatistiekDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public String[] getStatistiekTekstenVoorSpelerEnModus(String spelerNaam, String modusNaam) {
        String[] statistiek = new String[8];

        String sql = """
                SELECT
                    COUNT(DISTINCT ssi.spel_id) AS totaal_spellen,
                    SUM(CASE WHEN s.gewonnen_speler_id = sp.speler_id THEN 1 ELSE 0 END) AS gewonnen,
                    SUM(CASE WHEN s.gewonnen_speler_id IS NOT NULL AND s.gewonnen_speler_id <> sp.speler_id THEN 1 ELSE 0 END) AS verloren,
                    AVG(ssi.totale_score) AS gemiddelde_score,
                    SUM(ssi.totale_score) AS totaal_score,
                    AVG(EXTRACT(EPOCH FROM ssi.totaal_tijd)) AS gemiddelde_zet_tijd,
                    (
                        SELECT AVG(aantal_beurten)
                        FROM (
                            SELECT COUNT(*) AS aantal_beurten
                            FROM beurt b
                            JOIN spel s2 ON b.spel_id = s2.spel_id
                            JOIN speler sp2 ON b.speler_id = sp2.speler_id
                            WHERE sp2.speler_naam = ?
                              AND s2.modus_naam = ?
                            GROUP BY b.spel_id
                        ) AS beurt_per_spel
                    ) AS gemiddelde_aantal_zetten
                FROM speler sp
                JOIN speler_spel_info ssi ON sp.speler_id = ssi.speler_id
                JOIN spel s ON ssi.spel_id = s.spel_id
                WHERE sp.speler_naam = ?
                  AND s.modus_naam = ?
                """;

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, spelerNaam);
            statement.setString(2, modusNaam);
            statement.setString(3, spelerNaam);
            statement.setString(4, modusNaam);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    int totaalSpellen = rs.getInt("totaal_spellen");
                    int gewonnen = rs.getInt("gewonnen");
                    int verloren = rs.getInt("verloren");
                    double gemiddeldeScore = rs.getDouble("gemiddelde_score");
                    int totaalScore = rs.getInt("totaal_score");
                    double gemiddeldeZetTijd = rs.getDouble("gemiddelde_zet_tijd");
                    double gemiddeldeAantalZetten = rs.getDouble("gemiddelde_aantal_zetten");

                    if (totaalSpellen == 0) {
                        gemiddeldeScore = 0;
                        totaalScore = 0;
                        gemiddeldeZetTijd = 0;
                        gemiddeldeAantalZetten = 0;
                    }

                    double winVerlies = totaalSpellen > 0 ? (gewonnen * 100.0) / totaalSpellen : 0;

                    double gemiddeldeZetTijdMinuten = gemiddeldeZetTijd / 60.0;

                    statistiek[0] = "totaal spellen: " + totaalSpellen;
                    statistiek[1] = "gewonnen: " + gewonnen;
                    statistiek[2] = "verloren: " + verloren;
                    statistiek[3] = "% win/verlies: " + String.format("%.2f", winVerlies);
                    statistiek[4] = "gem zettijd: " + String.format("%.2f min", gemiddeldeZetTijdMinuten);
                    statistiek[5] = "gem aantal zetten: " + String.format("%.2f", gemiddeldeAantalZetten);
                    statistiek[6] = "gemiddelde score: " + String.format("%.2f", gemiddeldeScore);
                    statistiek[7] = "totaal score: " + totaalScore;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Fout bij ophalen van statistieken.", e);
        }

        for (int i = 0; i < statistiek.length; i++) {
            if (statistiek[i] == null) {
                statistiek[i] = "";
            }
        }

        return statistiek;
    }
}