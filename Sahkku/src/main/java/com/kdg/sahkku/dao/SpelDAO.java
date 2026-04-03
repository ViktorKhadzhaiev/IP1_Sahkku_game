package com.kdg.sahkku.dao;

import com.kdg.sahkku.model.Spel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpelDAO {
    private final DatabaseConnection databaseConnection;

    public SpelDAO() {
        this.databaseConnection = new DatabaseConnection();
    }

    public void create(Spel spel) {
        String sql = "INSERT INTO spel (speel_tijd, datum_spel, bord_grootte ,moeilijkheid_naam, modus_naam, gewonnen_speler_id, start_speler_id) VALUES (?,?,?,?,?,?,?)";

        try (Connection connection = databaseConnection.getConnection()) {
            if (connection == null) {
                System.err.println("Geen databankconnectie");
                return;
            }

            PreparedStatement statement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            statement.setTime(1, Time.valueOf(spel.getSpelTijd()));
            statement.setDate(2, Date.valueOf(spel.getDatum()));
            statement.setInt(3, spel.getBordGrootte().ordinal());
            statement.setInt(4, spel.getMoeilijkheid().ordinal());
            statement.setInt(5, spel.getModus().ordinal());
            statement.setInt(6, spel.getGewonnenSpeler().getSpelerId());
            statement.setInt(7, spel.getStartSpeler().getSpelerId());

            statement.executeUpdate();

            ResultSet resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                spel.setSpelId(resultSet.getInt(1));
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
    public List<String> retreiveAll()throws SQLException{
        List<String> spellen = new ArrayList<>();
        Connection connection = databaseConnection.getConnection();
        if(connection == null){
            throw new SQLException("geen databank gevonden");
        }else {
            Statement statement = connection.createStatement();
            Statement statement2 = connection.createStatement();
            try {
                ResultSet results;
                results = statement.executeQuery("SELECT s.spel_id, bord_grootte,w.speler_naam as winnaar,st.speler_naam as startspeler,modus_naam,datum_spel FROM spel s " +
                                                "INNER JOIN speler w on s.gewonnen_speler_id = speler_id " +
                                                "INNER JOIN speler st on s.start_speler_id = st.speler_id "/* +
                                                "INNER JOIN (SELECT ssi2.spel_id,speler_naam,totale_score FROM speler_spel_info ssi2 INNER JOIN speler sp on ssi2.speler_id = sp.speler_id LIMIT 1) p1 on p1.spel_id = s.spel_id " +
                                                "INNER JOIN (SELECT ssi2.spel_id,speler_naam,totale_score FROM speler_spel_info ssi2 INNER JOIN speler sp on ssi2.speler_id = sp.speler_id LIMIT 1 OFFSET 1) p2 on p2.spel_id = s.spel_id "*/);
                while(results.next()){
                    String res = "";
                    int spelId = results.getInt("spel_id");
                    //speler1,score1, speler2, score2, grootte bord, startspeler, winnaar, modus, datum

                    String bordgrootte = results.getString("bord_grootte");
                    String winnaar = results.getString("winnaar");
                    String startspeler = results.getString("startspeler");
                    String modus = results.getString("modus_naam");
                    Date datumSpel = results.getDate("datum_spel");

                    ResultSet resultsSpelers;
                    resultsSpelers = statement2.executeQuery("SELECT s.speler_naam, ssi.totale_score FROM speler_spel_info ssi INNER JOIN public.speler s on s.speler_id = ssi.speler_id WHERE spel_id ="+spelId+" ");
                    while(resultsSpelers.next()){
                        String naam = resultsSpelers.getString("speler_naam");
                        int score = resultsSpelers.getInt("totale_score");
                        res += String.format("%-21s %-12d", naam,score);
                    }
                    if(res.equals("")){
                        res += String.format("%-21s %-12d %-21s %-12d","---",0,"---",0);
                    }
                    res += String.format("%-12s %-16s %-13s %-10s %-30s", bordgrootte,startspeler,winnaar,modus,datumSpel.toString());
                    spellen.add(res);

                }

            }catch (SQLException e){
                System.err.println("probleem met databank -- retreiveAll, SpelDAO" + e.getMessage());
            }
        }
        return spellen;
    }

}
