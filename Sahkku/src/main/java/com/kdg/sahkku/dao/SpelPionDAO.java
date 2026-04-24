package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.SpelPion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpelPionDAO {
    private final DatabaseConnection databaseConnection;

    public SpelPionDAO() {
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
    public void vervangAllePionnenVanSpel(int spelId, List<SpelPion> pionStates) {
        String deleteSql = "DELETE FROM spel_pion WHERE spel_id = ?";
        String insertSql = """
                INSERT INTO spel_pion
                (spel_id, speler_id, pion_index, pion_type, looprichting_pion, gender_pion,
                 bord_rij, bord_kolom, positie_op_pad, is_actief, is_uit_spel, bestuurt_koning)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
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

                for (SpelPion state : pionStates) {
                    insertStatement.setInt(1, spelId);
                    insertStatement.setInt(2, state.getSpelerId());
                    insertStatement.setInt(3, state.getPionIndex());
                    insertStatement.setString(4, state.getPionType());
                    insertStatement.setString(5, state.getLooprichtingPion());
                    insertStatement.setString(6, state.getGenderPion());

                    if (state.getBordRij() == null) {
                        insertStatement.setNull(7, Types.INTEGER);
                    } else {
                        insertStatement.setInt(7, state.getBordRij());
                    }

                    if (state.getBordKolom() == null) {
                        insertStatement.setNull(8, Types.INTEGER);
                    } else {
                        insertStatement.setInt(8, state.getBordKolom());
                    }

                    if (state.getPositieOpPad() == null) {
                        insertStatement.setNull(9, Types.INTEGER);
                    } else {
                        insertStatement.setInt(9, state.getPositieOpPad());
                    }

                    insertStatement.setBoolean(10, state.isActief());
                    insertStatement.setBoolean(11, state.isUitSpel());
                    insertStatement.setBoolean(12, state.isBestuurtKoning());
                    insertStatement.addBatch();
                }

                insertStatement.executeBatch();
                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                System.err.println("Spel_pion opslaan mislukt");
                System.err.println(e.getMessage());
            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.err.println("Spel_pion databankfout");
            System.err.println(e.getMessage());
        }
    }

    public List<SpelPion> findBySpelId(int spelId) {
        List<SpelPion> pionnen = new ArrayList<>();

        String sql = """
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
                   bestuurt_koning
            FROM spel_pion
            WHERE spel_id = ?
            ORDER BY speler_id, pion_index
            """;try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return pionnen;
            }

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, spelId);

                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        pionnen.add(new SpelPion(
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
                                rs.getBoolean("bestuurt_koning")
                        ));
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