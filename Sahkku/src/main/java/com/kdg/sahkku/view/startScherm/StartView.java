package com.kdg.sahkku.view.startScherm;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

// De view klassen erven over van een Pane (kies zelf welke er het beste past)
// Voorlopig gebruiken we Pane
public class StartView extends Pane {
    // attibuten, deze private!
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
        // aanmaken van nodige nodes
        btnStart = new Button("Start");
        btnSpelregels = new Button ("Spelregels");
        btnRecentSpel = new Button("Recente spellen");
        btnStatistiek = new Button("Statistieken");
        btnAfsluiten = new Button("Afsluiten");
        lblSahkku = new Label("Sáhkku");
    }

    private void layoutNodes() {
        // positioneren in je Pane met juiste margin, padding, spacing,...
        VBox start = new VBox();
        start.setAlignment(Pos.CENTER);

    }

    //getters!! => package private
    //bv:  Button getBtnOk(){return btnOk;}
}
