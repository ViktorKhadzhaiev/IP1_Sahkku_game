package com.kdg.sahkku.view.leaderbord;

import com.kdg.sahkku.dao.LeaderbordDAO;
import com.kdg.sahkku.model.Leaderbord;
import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.model.Sorteren;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;

public class LeaderbordPresenter {
    private final SahkkuModel model;
    private final LeaderbordView view;
    private final ObservableList<String> leaderbordstring = FXCollections.observableArrayList();
    private ArrayList<Leaderbord> leaderbord = new ArrayList<>();

    // constructor
    public LeaderbordPresenter(SahkkuModel model, LeaderbordView view) {
        this.model = model;
        this.view = view;
        leaderbord = getLeaderbord();
        addEventHandlers();
        updateView();
    }

    private void updateView() {
        view.getListview().setItems(leaderbordString());
    }

    private ObservableList<String> leaderbordString() {
        ObservableList<String> items = FXCollections.observableArrayList();

        for (Leaderbord l : leaderbord) {
            String rij =
                    l.getSpeler() + ";" +
                            l.getSpellenGespeeld() + ";" +
                            l.getGewonnen() + ";" +
                            l.getVerloren() + ";" +
                            l.getWinPercentage() + ";" +
                            l.getTotaalGespeeld() + ";" +
                            l.getgemZetten() + ";" +
                            l.getGemTijdZet() + ";" +
                            l.getTotaalScore();

            items.add(rij);
        }

        return items;
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(event -> {
            Stage stage = (Stage) view.getScene().getWindow();
            stage.close();
        });
        view.getBtnNaam().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.NAAM);
            updateView();
        });
        view.getBtnGespeeld().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.GESPEELD);
            updateView();
        });
        view.getBtnGewonnen().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.GEWONNEN);
            updateView();
        });
        view.getBtnVerloren().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.VERLOREN);
            updateView();
        });
        view.getBtnWinst().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.WIN_PERCENTAGE);
            updateView();
        });
        view.getBtnTotaleSpeelTijd().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.TOTALE_SPEEL_TIJD);
            updateView();
        });
        view.getBtnGemZetten().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.GEM_ZETTEN);
            updateView();
        });
        view.getBtnGemTijdZet().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.GEM_TIJD_ZET);
            updateView();
        });
        view.getBtnTotaalScore().setOnAction(actionEvent -> {
            sortLeaderboard(Sorteren.TOTAAL_SCORE);
            updateView();
        });
    }

    private ArrayList<Leaderbord> getLeaderbord() {
        LeaderbordDAO dao = new LeaderbordDAO();

        ResultSet resultSet = dao.getLeaderbordData();

        if (resultSet != null) {
            try {
                while (resultSet.next()) {
                    Leaderbord entry = new Leaderbord(
                            resultSet.getString(1),
                            resultSet.getInt(2),
                            resultSet.getInt(3),
                            resultSet.getInt(4),
                            resultSet.getTime(5).toLocalTime(),
                            resultSet.getDouble(6),
                            resultSet.getTime(7).toLocalTime()
                    );
                    leaderbord.add(entry);
                }
                resultSet.close();
            } catch (SQLException e) {
                System.out.println("Fout bij ophalen leaderbord: " + e.getMessage());
            }
        }

        return leaderbord;
    }

    private void sortLeaderboard(Sorteren sorteren) {
        switch (sorteren) {
            case NAAM -> leaderbord.sort(Comparator.comparing(Leaderbord::getSpeler));
            case GEWONNEN -> leaderbord.sort(Comparator.comparing(Leaderbord::getGewonnen).reversed());
            case VERLOREN -> leaderbord.sort(Comparator.comparing(Leaderbord::getVerloren).reversed());
            case GESPEELD -> leaderbord.sort(Comparator.comparing(Leaderbord::getSpellenGespeeld).reversed());
            case TOTAAL_SCORE -> leaderbord.sort(Comparator.comparing(Leaderbord::getTotaalScore).reversed());
            case TOTALE_SPEEL_TIJD -> leaderbord.sort(Comparator.comparing(Leaderbord::getTotaalGespeeld).reversed());
            case GEM_ZETTEN -> leaderbord.sort(Comparator.comparing(Leaderbord::getgemZetten).reversed());
            case WIN_PERCENTAGE -> leaderbord.sort(Comparator.comparing(Leaderbord::getWinPercentage).reversed());
            case GEM_TIJD_ZET -> leaderbord.sort(Comparator.comparing(Leaderbord::getGemTijdZet).reversed());
            case null, default -> throw new RuntimeException("Sort Option for leaderboard unknown.");
        }
    }
}
