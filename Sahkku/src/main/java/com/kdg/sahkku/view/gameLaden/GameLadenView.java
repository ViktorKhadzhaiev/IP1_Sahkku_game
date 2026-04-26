package com.kdg.sahkku.view.gameLaden;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;;

public class GameLadenView extends BorderPane {
    private Label lblSpelLaden;
    private Button btnTerug;

    public GameLadenView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        lblSpelLaden = new Label("Spel Laden");
        btnTerug = new Button("Terug");
    }

    private void layoutNodes() {
        StackPane spelLaden = new StackPane();
        spelLaden.getChildren().addAll(this.lblSpelLaden, this.btnTerug);
        spelLaden.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblSpelLaden, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(spelLaden);
        spelLaden.getStyleClass().add("header");
    }

    Button getBtnTerug() {
        return btnTerug;
    }
}
