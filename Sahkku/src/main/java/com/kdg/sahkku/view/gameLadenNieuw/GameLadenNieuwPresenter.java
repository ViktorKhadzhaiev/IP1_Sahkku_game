package com.kdg.sahkku.view.gameLadenNieuw;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenPresenter;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenView;
import com.kdg.sahkku.view.gameLaden.GameLadenPresenter;
import com.kdg.sahkku.view.gameLaden.GameLadenView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.scene.control.Alert;

public class GameLadenNieuwPresenter {
    private final SahkkuModel model;
    private final GameLadenNieuwView view;

    public GameLadenNieuwPresenter(SahkkuModel model, GameLadenNieuwView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(event ->
        {
            StartView startView = new StartView();
            new StartPresenter(model, startView);
            view.getScene().setRoot(startView);
        });


        view.getBtnNieuwSpel().setOnAction(event -> {
                GameInstellingenView gameInstellingenView = new GameInstellingenView();
                new GameInstellingenPresenter(model, gameInstellingenView);
                view.getScene().setRoot(gameInstellingenView);
        });

        // MOET NOG GELINKT WORDEN MET SPEL_LADEN KLASSE (BESTAAT NU NOG NIET)
        view.getBtnLadenSpel().setOnAction(event -> {

            if (model.isDatabankBeschikbaar()) {
                GameLadenView gameLadenView = new GameLadenView();
                new GameLadenPresenter(model, gameLadenView);
                view.getScene().setRoot(gameLadenView);
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Databank waarschuwing");
                alert.setHeaderText("Spel laden is niet beschikbaar!");
                alert.setContentText("De databank is momenteel niet bereikbaar. Je kan wel verder spelen.");
                alert.showAndWait();
            }
        });
    }

    private void updateView() {

    }
}
