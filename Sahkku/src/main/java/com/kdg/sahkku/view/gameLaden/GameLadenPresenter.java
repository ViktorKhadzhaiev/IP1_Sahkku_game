package com.kdg.sahkku.view.gameLaden;

import com.kdg.sahkku.dao.SpelDAO;
import com.kdg.sahkku.model.GepauzeerdSpel;
import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.bord.BordPresenter;
import com.kdg.sahkku.view.bord.BordView;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;

public class GameLadenPresenter {
    private SahkkuModel model;
    private GameLadenView view;

    public GameLadenPresenter(SahkkuModel model, GameLadenView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(e -> {
            GameLadenNieuwView gameLadenNieuwView = new GameLadenNieuwView();
            new GameLadenNieuwPresenter(model, gameLadenNieuwView);
            view.getScene().setRoot(gameLadenNieuwView);
            gameLadenNieuwView.getScene().getWindow().sizeToScene();
            gameLadenNieuwView.getScene().getWindow().setHeight(450);
        });
    }

    private void updateView() {
        vulGepauzeerdSpel();
    }

    public void addWindowEventHandlers() {
    }

    private void vulGepauzeerdSpel() {
        SpelDAO spelDAO = new SpelDAO();
        List<GepauzeerdSpel> pausedGames = spelDAO.findPausedGames();

        for (GepauzeerdSpel spel : pausedGames) {
            view.getTpSpelLaden().getChildren().add(createItem(spel));
        }
    }

    private Node createItem(GepauzeerdSpel spel) {
        GridPane gridPane = new GridPane();
        gridPane.setPrefWidth(300);
        gridPane.setHgap(5);
        gridPane.setVgap(5);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);

        gridPane.getColumnConstraints().addAll(col1, col2);

        gridPane.setUserData(spel);

        gridPane.add(makeField("Speler 1", spel.getSpeler1_naam()), 0, 0);
        gridPane.add(makeField("Speler 2", spel.getSpeler2_naam()), 0, 1);
        gridPane.add(makeField("Startspeler", spel.getStartSpeler_naam()), 0, 2);
        gridPane.add(makeField("Bord", spel.getBord_grootte()), 0, 3);
        gridPane.add(makeField("Modus", spel.getModus()), 0, 4);

        gridPane.add(makeField("Score", String.valueOf(spel.getSpeler1_score())), 1, 0);
        gridPane.add(makeField("Score", String.valueOf(spel.getSpeler2_score())), 1, 1);
        gridPane.add(makeField("Speeltijd", String.valueOf(spel.getSpeeltijd())), 1, 2);
        gridPane.add(makeField("Datum", spel.getDatum().toString()), 1, 3);
        gridPane.add(makeField("Moeilijkheid", spel.getMoeilijkheidsgraad()), 1, 4);

        gridPane.getStyleClass().add("spelLaden");


        gridPane.setOnMouseClicked(event -> {
            GepauzeerdSpel s = (GepauzeerdSpel) gridPane.getUserData();
            System.out.println("Spel laden: " + s.getSpel_id());
            model.laadOpgeslagenSpel(s.getSpel_id());
            BordView bordView = new BordView();
            new BordPresenter(model, bordView);
            Stage spelLadenStage = new Stage();
            Scene spelLadenScene = new Scene(bordView);
            spelLadenStage.setScene(spelLadenScene);
            spelLadenStage.setTitle("Sáhkku");
            spelLadenStage.getIcons().add(new Image("/IconGame.png"));
            spelLadenScene.getStylesheets().add("/style.css");
            ((Stage) view.getScene().getWindow()).close();
            spelLadenStage.showAndWait();
        });

        return gridPane;
    }

    private Node makeField(String label, String value) {
        HBox box = new HBox(5);
        Label l = new Label(label + ":");
        l.getStyleClass().add("spelLadenBold");

        Label v = new Label(value);

        box.getChildren().addAll(l, v);

        return box;
    }
}

