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
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class StartPresenter {
    private final SahkkuModel model;
    private final StartView view;

    // constructor
    public StartPresenter(SahkkuModel model, StartView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnStart().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                GameLadenNieuwView gameLadenNieuwView = new GameLadenNieuwView();
                new GameLadenNieuwPresenter(model, gameLadenNieuwView);

                view.getScene().setRoot(gameLadenNieuwView);
            }
        });

        view.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                SpelregelsView spelregelsView = new SpelregelsView();
                new SpelregelsPresenter(model, spelregelsView);
                Stage spelregelStage = new Stage();
                spelregelStage.getIcons().add(new Image("/SpelregelsFoto.png"));
                spelregelStage.setTitle("Spelregels");

                Scene scene = new Scene(spelregelsView);
                scene.getStylesheets().add("/style.css");

                spelregelStage.setScene(scene);
                spelregelStage.showAndWait();
            }
        });

        view.getBtnRecentSpel().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                if (model.isDatabankBeschikbaar()) {
                    RecentSpelView recentSpelView = new RecentSpelView();
                    new RecentSpelPresenter(model, recentSpelView);

                    view.getScene().setRoot(recentSpelView);
                    recentSpelView.getScene().getWindow().sizeToScene();
                    recentSpelView.getScene().getWindow().setWidth(770);
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Databank waarschuwing");
                    alert.setHeaderText("Recente spellen zijn niet beschikbaar!");
                    alert.setContentText("De databank is momenteel niet bereikbaar. Je kan wel verder spelen.");
                    alert.showAndWait();
                }


            }
        });

        view.getBtnStatistiek().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                if (model.isDatabankBeschikbaar()) {
                    StatistiekView statistiekView = new StatistiekView();
                    new StatistiekPresenter(model, statistiekView);

                    view.getScene().setRoot(statistiekView);
                    statistiekView.getScene().getWindow().sizeToScene();
                    statistiekView.getScene().getWindow().setWidth(650);
                    statistiekView.getScene().getWindow().setHeight(500);
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Databank waarschuwing");
                    alert.setHeaderText("Statistieken zijn niet beschikbaar!");
                    alert.setContentText("De databank is momenteel niet bereikbaar. Je kan wel verder spelen.");
                    alert.showAndWait();
                }

            }
        });

        view.getBtnAfsluiten().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setHeaderText("Hierdoor stopt het spel!");
                alert.setContentText("Ben je zeker?");
                alert.setTitle("Opgelet");
                alert.getButtonTypes().clear();
                ButtonType neen = new ButtonType("Neen");
                ButtonType ja = new ButtonType("Ja");
                alert.getButtonTypes().addAll(neen, ja);
                Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
                stage.getIcons().add(new Image("/IconGame.png"));
                alert.showAndWait();

                if (alert.getResult() == null || alert.getResult().equals(neen)) {
                    event.consume();
                } else {
                    Platform.exit();
                }
            }
        });


    }

    public void addWindowEventHandlers() {
        view.getScene().getWindow().setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setHeaderText("Hierdoor stopt het spel!");
                alert.setContentText("Ben je zeker?");
                alert.setTitle("Opgelet");
                alert.getButtonTypes().clear();
                ButtonType neen = new ButtonType("Neen");
                ButtonType ja = new ButtonType("Ja");
                alert.getButtonTypes().addAll(neen, ja);
                Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
                stage.getIcons().add(new Image("/IconGame.png"));
                alert.showAndWait();

                if (alert.getResult() == null || alert.getResult().equals(neen)) {
                    event.consume();
                }
            }
        });
    }

    private void updateView() {
        if (!model.isDatabankBeschikbaar()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Databank waarschuwing");
            alert.setHeaderText("Databank is niet verbonden");
            alert.setContentText("De databank is momenteel niet bereikbaar. Je kan wel verder spelen.");
            alert.showAndWait();
        }
    }

}
