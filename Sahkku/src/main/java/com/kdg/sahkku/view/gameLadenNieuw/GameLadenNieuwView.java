package com.kdg.sahkku.view.gameLadenNieuw;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GameLadenNieuwView extends BorderPane {
    private Label lblGame;
    private Button btnTerug;
    private Label lblLadenSpel;
    private Button btnNieuwSpel;
    private Button btnLadenSpel;

    public GameLadenNieuwView() {
        this.initialiseNodes();
        this.layoutNodes();
    }

    private void initialiseNodes() {
        lblGame = new Label("Sáhkku");
        btnTerug = new Button("Terug");
        lblLadenSpel = new Label("Spel Laden");
        btnNieuwSpel = new Button("Nieuw Spel");
        btnLadenSpel = new Button("Spel laden");
    }

    private void layoutNodes() {
        StackPane gameLadenNieuwStack = new StackPane();
        gameLadenNieuwStack.getChildren().addAll(lblGame, btnTerug);
        gameLadenNieuwStack.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblGame, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.CENTER_RIGHT);
        this.setTop(gameLadenNieuwStack);
        VBox gameLadenNieuwVbox = new VBox();
        gameLadenNieuwVbox.getChildren().addAll(lblLadenSpel, btnNieuwSpel, btnLadenSpel);
        gameLadenNieuwVbox.setPadding(new Insets(20));
        gameLadenNieuwVbox.setSpacing(10);
        gameLadenNieuwVbox.setAlignment(Pos.CENTER);
        this.setCenter(gameLadenNieuwVbox);

        // styling
        gameLadenNieuwStack.getStyleClass().add("header");
        btnNieuwSpel.getStyleClass().add("buttons");
        btnLadenSpel.getStyleClass().add("buttons");
    }


    public Button getBtnTerug() {
        return btnTerug;
    }

    public Button getBtnNieuwSpel() {
        return btnNieuwSpel;
    }

    public Button getBtnLadenSpel() {
        return btnLadenSpel;
    }
}
