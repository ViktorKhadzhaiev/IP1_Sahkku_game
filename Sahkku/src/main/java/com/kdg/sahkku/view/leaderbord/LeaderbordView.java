package com.kdg.sahkku.view.leaderbord;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class LeaderbordView extends BorderPane {
    private Button btnTerug;
    private Label lblLeaderbord;
    private ListView<String> listView;
    private Button btnNaam;
    private Button btnGespeeld;
    private Button btnGewonnen;
    private Button btnVerloren;
    private Button btnWinst;
    private Button btnTotaleSpeelTijd;
    private Button btnGemZetten;
    private Button btnGemTijdZet;
    private Button btnTotaalScore;


    public LeaderbordView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        btnTerug = new Button("Terug");
        lblLeaderbord = new Label("Leaderbord");
        listView = new ListView<>();
        btnNaam = new Button("naam speler");
        btnGespeeld = new Button("aantal gespeeld");
        btnGewonnen = new Button("gewonnen");
        btnVerloren = new Button("verloren");
        btnWinst = new Button("winst %");
        btnTotaleSpeelTijd = new Button("totale speeltijd");
        btnGemZetten = new Button("gem aantal zetten");
        btnGemTijdZet = new Button("gem tijd/zet");
        btnTotaalScore = new Button("totaalscore");
    }

    private void layoutNodes() {
        StackPane leaderbord = new StackPane();
        leaderbord.getChildren().addAll(this.lblLeaderbord, this.btnTerug);
        leaderbord.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblLeaderbord, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(leaderbord);
        leaderbord.getStyleClass().add("header");

        HBox knoppen = new HBox();
        knoppen.setPadding(new Insets(10));
        knoppen.setMinWidth(100);
        knoppen.setMaxHeight(10);
        knoppen.setAlignment(Pos.CENTER_LEFT);
        knoppen.getChildren().addAll(btnNaam, btnGespeeld, btnGewonnen, btnVerloren, btnWinst, btnTotaleSpeelTijd, btnGemZetten, btnGemTijdZet, btnTotaalScore);

        VBox tabel = new VBox();
        tabel.getChildren().addAll(knoppen, listView);
        tabel.setAlignment(Pos.CENTER);
        this.setCenter(tabel);
    }

    Button getBtnTerug() {return btnTerug;}
    Button getBtnNaam() {return btnNaam;}
    Button getBtnGespeeld() {return btnGespeeld;}
    Button getBtnGewonnen() {return btnGewonnen;}
    Button getBtnVerloren() {return btnVerloren;}
    Button getBtnWinst() {return btnWinst;}
    Button getBtnTotaleSpeelTijd() {return btnTotaleSpeelTijd;}
    Button getBtnGemZetten() {return btnGemZetten;}
    Button getBtnGemTijdZet() {return btnGemTijdZet;}
    Button getBtnTotaalScore() {return btnTotaalScore;}
    ListView<String> getListview() {return listView;}
}
