package com.kdg.sahkku.view.gamemodus;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GamemodusView extends BorderPane{
    private Label lblSpelModussen;
    private Button btnTerug;
    private Label lblGamemodus;
    private Label lblVerovering;
    private Label lblVeroveringUitleg;
    private Label lblKing;
    private Label lblKingUitleg;
    private Label lblTime;
    private Label lblTimeUitleg;

    public GamemodusView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        lblSpelModussen = new Label("Spelmodussen");
        btnTerug = new Button ("Terug");
        lblGamemodus = new Label("Gamemodussen:");
        lblVerovering = new Label("Verovering");
        lblVeroveringUitleg = new Label("In deze modus wint de persoon die het volledige leger van zijn tegenstander uitmoordt.");
        lblKing = new Label("King's quest");
        lblKingUitleg = new Label("In deze modus wint de persoon die de koning bezit wanneer de timer afgaat.");
        lblTime = new Label("Time run");
        lblTimeUitleg = new Label("In deze modus wint de persoon die de hoogste score heeft wanneer de timer afgaat.");
    }

    private void layoutNodes() {
        StackPane spelModussen = new StackPane();
        spelModussen.getChildren().addAll(this.lblSpelModussen, this.btnTerug);
        spelModussen.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblSpelModussen, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(spelModussen);

        VBox verovering = new VBox();
        verovering.getChildren().addAll(lblVerovering, lblVeroveringUitleg);
        verovering.setAlignment(Pos.TOP_CENTER);
        verovering.setSpacing(5);
        verovering.setPadding(new Insets(10));
        lblVeroveringUitleg.setWrapText(true);

        VBox king = new VBox();
        king.getChildren().addAll(lblKing, lblKingUitleg);
        king.setAlignment(Pos.TOP_CENTER);
        king.setSpacing(5);
        king.setPadding(new Insets(10));
        lblKingUitleg.setWrapText(true);

        VBox time = new VBox();
        time.getChildren().addAll(lblTime, lblTimeUitleg);
        time.setAlignment(Pos.TOP_CENTER);
        time.setSpacing(5);
        time.setPadding(new Insets(10));
        lblTimeUitleg.setWrapText(true);

        HBox modus = new HBox();
        modus.getChildren().addAll(verovering, king, time);
        modus.setSpacing(10);
        modus.setPadding(new Insets(10));
        this.setCenter(modus);

        // styling
        spelModussen.getStyleClass().add("header");
        verovering.getStyleClass().add("game-modussen");
        king.getStyleClass().add("game-modussen");
        time.getStyleClass().add("game-modussen");
        lblVerovering.getStyleClass().add("vetgedrukte-letters");
        lblKing.getStyleClass().add("vetgedrukte-letters");
        lblTime.getStyleClass().add("vetgedrukte-letters");
    }

    Button getBtnTerug() {
        return btnTerug;
    }
}
