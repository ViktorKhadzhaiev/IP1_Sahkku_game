package com.kdg.sahkku.view.leaderbord;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class LeaderbordView extends BorderPane {
    private Button btnTerug;
    private Label lblLeaderbord;

    public LeaderbordView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        btnTerug = new Button("Terug");
        lblLeaderbord = new Label("Leaderbord");
    }

    private void layoutNodes() {
        StackPane leaderbord = new StackPane();
        leaderbord.getChildren().addAll(this.lblLeaderbord, this.btnTerug);
        leaderbord.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblLeaderbord, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(leaderbord);
        leaderbord.getStyleClass().add("header");
    }

    Button getBtnTerug() {return btnTerug;}
}
