package com.kdg.sahkku.view.startScherm;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import com.kdg.sahkku.view.recentSpel.RecentSpelPresenter;
import com.kdg.sahkku.view.recentSpel.RecentSpelView;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import com.kdg.sahkku.view.statistiek.StatistiekPresenter;
import com.kdg.sahkku.view.statistiek.StatistiekView;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

public class StartPresenter {
    private SahkkuModel model;
    private StartView view;

    // constructor
    public StartPresenter(SahkkuModel model, StartView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
    }

    private void addEventHandlers() {
        view.getBtnStart().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                /*GameLadenNieuwView gameLadenNieuwView = new GameLadenNieuwView();
                GameLadenNieuwPresenter gameLadenNieuwPresenter = new GameLadenNieuwPresenter(model, gameLadenNieuwView);

                view.getScene().setRoot(gameLadenNieuwPresenter);
                gameLadenNieuwView.getScene().getWindow().sizeToScene();*/
            }});

        view.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                /*SpelregelsView spelregelsView = new SpelregelsView();
                SpelregelsPresenter spelregelsPresenter = new SpelregelsPresenter(model, spelregelsView);
                Stage spelregelStage = new Stage();*/

            }});

        view.getBtnRecentSpel().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                /*RecentSpelView recentSpelView = new RecentSpelView();
                RecentSpelPresenter recentSpelPresenter = new RecentSpelPresenter(model, recentSpelView);

                view.getScene().setRoot(recentSpelPresenter);
                recentSpelView.getScene().getWindow().sizeToScene();*/
            }});

        view.getBtnStatistiek().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                /*StatistiekView statistiekView = new StatistiekView();
                StatistiekPresenter statistiekPresenter = new StatistiekPresenter(model, statistiekView);

                view.getScene().setRoot(statistiekPresenter);
                statistiekView.getScene().getWindow().sizeToScene();*/
            }});

        view.getBtnAfsluiten().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                Platform.exit();
            }});
    }

}
