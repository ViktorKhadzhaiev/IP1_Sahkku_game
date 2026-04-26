package com.kdg.sahkku.view.statistiek;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.leaderbord.LeaderbordPresenter;
import com.kdg.sahkku.view.leaderbord.LeaderbordView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class StatistiekPresenter {
    private final SahkkuModel model;
    private final StatistiekView view;

    public StatistiekPresenter(SahkkuModel model, StatistiekView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(event -> {
            StartView startView = new StartView();
            new StartPresenter(model, startView);

            view.getScene().setRoot(startView);
            startView.getScene().getWindow().sizeToScene();
        });
        view.getBtnLeaderbord().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                LeaderbordView leaderbordView = new LeaderbordView();
                new LeaderbordPresenter(model, leaderbordView);

                Stage leaderbordStage = new Stage();
                leaderbordStage.setTitle("Leaderbord");
                leaderbordStage.getIcons().add(new Image("/IconGame.png")); // Icon voor een game
                leaderbordStage.setResizable(false);

                Scene scene = new Scene(leaderbordView);
                scene.getStylesheets().add("/style.css");

                leaderbordStage.setScene(scene);
                leaderbordStage.showAndWait();
            }
        });

        view.getListSpelers().setOnAction(actionEvent -> updateStatistiekenVanGekozenSpeler());
    }

    private void updateView() {
        view.setSpelers(model.getAlleSpelerNamen());
    }

    public void addWindowEventHandlers() {
    }

    private void updateStatistiekenVanGekozenSpeler() {
        String spelerNaam = view.getListSpelers().getValue();

        if (spelerNaam == null || spelerNaam.isBlank()) {
            return;
        }

        String[] verovering = model.getStatistiekVeroveringTeksten(spelerNaam);
        String[] kingsQuest = model.getStatistiekKingsQuestTeksten(spelerNaam);
        String[] timeRun = model.getStatistiekTimeRunTeksten(spelerNaam);

        view.setVeroveringStatistiek(
                verovering[0], verovering[1], verovering[2], verovering[3],
                verovering[4], verovering[5], verovering[6], verovering[7]
        );

        view.setKingsQuestStatistiek(
                kingsQuest[0], kingsQuest[1], kingsQuest[2], kingsQuest[3],
                kingsQuest[4], kingsQuest[5], kingsQuest[6], kingsQuest[7]
        );

        view.setTimeRunStatistiek(
                timeRun[0], timeRun[1], timeRun[2], timeRun[3],
                timeRun[4], timeRun[5], timeRun[6], timeRun[7]
        );
    }
}
