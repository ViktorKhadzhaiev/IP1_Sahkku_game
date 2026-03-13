package com.kdg.sahkku.view.gameLadenNieuw;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenPresenter;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class GameLadenNieuwPresenter {
    private SahkkuModel sahkkuModel;
    private GameLadenNieuwView gameLadenNieuwView;

    public GameLadenNieuwPresenter(SahkkuModel sahkkuModel, GameLadenNieuwView gameladenNieuwView) {
        this.sahkkuModel = sahkkuModel;
        this.gameLadenNieuwView = gameladenNieuwView;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        gameLadenNieuwView.getBtnTerug().setOnAction(event ->
        {
            StartView startView = new StartView();
            StartPresenter startPresenter = new StartPresenter(sahkkuModel, startView);
            gameLadenNieuwView.getScene().setRoot(startView);
        });

        // klasse GameInstellingenPresenter nog niet volledig uitgewerkt -> voor nu in commentaar
//        gameLadenNieuwView.getBtnNieuwSpel().setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent actionEvent) {
//                GameInstellingenView gameInstellingenView = new GameInstellingenView();
//                GameInstellingenPresenter gameInstellingenPresenter = new GameInstellingenPresenter(sahkkuModel, GameInstellingenView);
//                gameLadenNieuwView.getScene().setRoot(gameInstellingenView);
//            }
//        });

        // MOET NOG GELINKT WORDEN MET SPEL_LADEN KLASSE (BESTAAT NU NOG NIET)
//        gameLadenNieuwView.getBtnLadenSpel().setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent actionEvent) {
//
//            }
//        });
    }

    private void updateView() {

    }
}
