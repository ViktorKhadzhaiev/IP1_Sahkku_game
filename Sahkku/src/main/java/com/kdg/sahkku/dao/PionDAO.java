package com.kdg.sahkku.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PionDAO {
    private final DatabaseConnection databaseConnection;

    public PionDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    /**
     * Vervangt alle opgeslagen pionnen van één spel in de databank.
     *
     * <p>De methode verwijdert eerst alle bestaande pionnen van het opgegeven spel
     * en voegt daarna de nieuwe piontoestand opnieuw toe. Dit gebeurt binnen één transactie,
     * zodat de databank consistent blijft als er een fout optreedt.
     *
     * @param spelId het ID van het spel waarvan de pionnen opgeslagen worden
     * @param pionStates de lijst met piontoestanden die opgeslagen moet worden
     */
    public void vervangAllePionnenVanSpel(int spelId, List<Object[]> pionStates) {
        String deleteSql = "DELETE FROM pion WHERE spel_id = ?";
        String insertSql = """
                INSERT INTO pion
                (spel_id, speler_id, pion_index, pion_type, looprichting_pion, gender_pion,
                 bord_rij, bord_kolom, positie_op_pad, is_actief, is_uit_spel, bestuurt_koning,is_verslagen)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)
                """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            connection.setAutoCommit(false);

            try (
                    PreparedStatement deleteStatement = connection.prepareStatement(deleteSql);
                    PreparedStatement insertStatement = connection.prepareStatement(insertSql)
            ) {
                deleteStatement.setInt(1, spelId);
                deleteStatement.executeUpdate();

                for (Object[] state : pionStates) {
                    insertStatement.setInt(1, spelId);

                    // not null toelaten voor speler_id als er nog geen enkele speler de koning bestuurt
                    if (state[0] == null) {
                        insertStatement.setNull(2, Types.INTEGER);
                    } else {
                        insertStatement.setInt(2, (Integer) state[0]);
                    }

                    insertStatement.setInt(3, (Integer) state[1]);
                    insertStatement.setString(4, (String) state[2]);
                    insertStatement.setString(5, (String) state[3]);
                    insertStatement.setString(6, (String) state[4]);

                    if (state[5] == null) {
                        insertStatement.setNull(7, Types.INTEGER);
                    } else {
                        insertStatement.setInt(7, (Integer) state[5]);
                    }

                    if (state[6] == null) {
                        insertStatement.setNull(8, Types.INTEGER);
                    } else {
                        insertStatement.setInt(8, (Integer) state[6]);
                    }

                    if (state[7] == null) {
                        insertStatement.setNull(9, Types.INTEGER);
                    } else {
                        insertStatement.setInt(9, (Integer) state[7]);
                    }

                    insertStatement.setBoolean(10, (Boolean) state[8]);
                    insertStatement.setBoolean(11, (Boolean) state[9]);
                    insertStatement.setBoolean(12, (Boolean) state[10]);
                    insertStatement.setBoolean(13, (Boolean) state[11]);

                    insertStatement.addBatch();
                }

                insertStatement.executeBatch();
                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                System.err.println("Pion opslaan mislukt");
                System.err.println(e.getMessage());
            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.err.println("Pion databankfout");
            System.err.println(e.getMessage());
        }
    }

    public List<Object[]> findBySpelId(int spelId) {
        List<Object[]> pionnen = new ArrayList<>();String sql = """
            SELECT speler_id,
                   pion_index,
                   pion_type,
                   looprichting_pion,
                   gender_pion,
                   bord_rij,
                   bord_kolom,
                   positie_op_pad,
                   is_actief,
                   is_uit_spel,
                   bestuurt_koning,
                   is_verslagen
            FROM pion
            WHERE spel_id = ?
            ORDER BY speler_id, pion_index
            """;

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return pionnen;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);

                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        pionnen.add(new Object[]{
                                rs.getInt("speler_id"),
                                rs.getInt("pion_index"),
                                rs.getString("pion_type"),
                                rs.getString("looprichting_pion"),
                                rs.getString("gender_pion"),
                                (Integer) rs.getObject("bord_rij"),
                                (Integer) rs.getObject("bord_kolom"),
                                (Integer) rs.getObject("positie_op_pad"),
                                rs.getBoolean("is_actief"),
                                rs.getBoolean("is_uit_spel"),
                                rs.getBoolean("bestuurt_koning"),
                                rs.getBoolean("is_verslagen")
                        });
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Spelpionnen ophalen mislukt");
            System.err.println(e.getMessage());
        }

        return pionnen;
    }
}