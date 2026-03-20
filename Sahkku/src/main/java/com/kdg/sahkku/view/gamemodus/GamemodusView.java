package com.kdg.sahkku.view.gamemodus;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GamemodusView extends BorderPane{
    private Label lblSahkku;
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
        lblSahkku = new Label("Sáhkku");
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
        HBox sahkku = new HBox();
        sahkku.getChildren().addAll(lblSahkku, btnTerug);
        this.setTop(sahkku);

        VBox verovering = new VBox();
        verovering.getChildren().addAll(lblVerovering, lblVeroveringUitleg);
        //verovering.setStyle();

        VBox king = new VBox();
        king.getChildren().addAll(lblKing, lblKingUitleg);

        VBox time = new VBox();
        time.getChildren().addAll(lblTime, lblTimeUitleg);

        HBox modus = new HBox();
        modus.getChildren().addAll(verovering, king, time);
        this.setCenter(modus);


        //start.setAlignment(Pos.CENTER);

        //BorderPane.setMargin(start,new Insets(20));
    }

    Button getBtnTerug() {return btnTerug;}
}
