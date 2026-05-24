package com.kdg.sahkku.view.startScherm;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class StartView extends BorderPane {
    private Button btnStart;
    private Button btnSpelregels;
    private Button btnRecentSpel;
    private Button btnStatistiek;
    private Button btnAfsluiten;
    private Label lblSahkku;

    public StartView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        btnStart = new Button("Start");
        btnSpelregels = new Button("Spelregels");
        btnRecentSpel = new Button("Recente spellen");
        btnStatistiek = new Button("Statistieken");
        btnAfsluiten = new Button("Afsluiten");
        lblSahkku = new Label("Sáhkku");
    }

    private void layoutNodes() {
        HBox header = new HBox(lblSahkku);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(10));
        header.getStyleClass().add("header");
        this.setTop(header);

        VBox start = new VBox();
        start.setAlignment(Pos.CENTER);
        start.getChildren().addAll(btnStart, btnSpelregels, btnRecentSpel, btnStatistiek, btnAfsluiten);
        start.setSpacing(10);
        this.setCenter(start);

        btnStart.setMaxWidth(Double.MAX_VALUE);
        btnSpelregels.setMaxWidth(Double.MAX_VALUE);
        btnRecentSpel.setMaxWidth(Double.MAX_VALUE);
        btnStatistiek.setMaxWidth(Double.MAX_VALUE);
        btnAfsluiten.setMaxWidth(Double.MAX_VALUE);

        btnStart.getStyleClass().add("buttons");
        btnSpelregels.getStyleClass().add("buttons");
        btnRecentSpel.getStyleClass().add("buttons");
        btnStatistiek.getStyleClass().add("buttons");
        btnAfsluiten.getStyleClass().add("buttons");


        BorderPane.setMargin(start, new Insets(20));
    }

    Button getBtnStart() {
        return btnStart;
    }

    Button getBtnSpelregels() {
        return btnSpelregels;
    }

    Button getBtnRecentSpel() {
        return btnRecentSpel;
    }

    Button getBtnStatistiek() {
        return btnStatistiek;
    }

    Button getBtnAfsluiten() {
        return btnAfsluiten;
    }

}
