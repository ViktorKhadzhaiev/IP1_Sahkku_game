package com.kdg.sahkku.view.leaderbord;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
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

        listView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    String[] delen = item.split(";");

                    Label lblNaam = maakKolomLabel(neemWaarde(delen, 0), 110);
                    Label lblGespeeld = maakKolomLabel(neemWaarde(delen, 1), 100);
                    Label lblGewonnen = maakKolomLabel(neemWaarde(delen, 2), 80);
                    Label lblVerloren = maakKolomLabel(neemWaarde(delen, 3), 80);
                    Label lblWinst = maakKolomLabel(neemWaarde(delen, 4), 80);
                    Label lblTotaleTijd = maakKolomLabel(neemWaarde(delen, 5), 120);
                    Label lblGemZetten = maakKolomLabel(neemWaarde(delen, 6), 110);
                    Label lblGemTijdZet = maakKolomLabel(neemWaarde(delen, 7), 100);
                    Label lblTotaalScore = maakKolomLabel(neemWaarde(delen, 8), 100);

                    HBox.setMargin(lblVerloren, new Insets(0, 0, 0, -30));
                    HBox.setMargin(lblWinst, new Insets(0, 0, 0, -30));
                    HBox.setMargin(lblTotaleTijd, new Insets(0, 0, 0, -30));
                    HBox.setMargin(lblGemZetten, new Insets(0, 0, 0, -10));
                    HBox.setMargin(lblGemTijdZet, new Insets(0, 0, 0, -30));
                    HBox.setMargin(lblTotaalScore, new Insets(0, 0, 0, -20));

                    HBox rij = new HBox(
                            lblNaam,
                            lblGespeeld,
                            lblGewonnen,
                            lblVerloren,
                            lblWinst,
                            lblTotaleTijd,
                            lblGemZetten,
                            lblGemTijdZet,
                            lblTotaalScore
                    );
                    rij.setSpacing(5);

                    setText(null);
                    setGraphic(rij);
                }
            }
        });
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

    private Label maakKolomLabel(String tekst, double breedte) {
        Label label = new Label(tekst);
        label.setMinWidth(breedte);
        return label;
    }

    private String neemWaarde(String[] delen, int index) {
        if (index < delen.length && delen[index] != null && !delen[index].isBlank()) {
            return delen[index];
        }
        return "-";
    }

    Button getBtnTerug() {
        return btnTerug;
    }

    Button getBtnNaam() {
        return btnNaam;
    }

    Button getBtnGespeeld() {
        return btnGespeeld;
    }

    Button getBtnGewonnen() {
        return btnGewonnen;
    }

    Button getBtnVerloren() {
        return btnVerloren;
    }

    Button getBtnWinst() {
        return btnWinst;
    }

    Button getBtnTotaleSpeelTijd() {
        return btnTotaleSpeelTijd;
    }

    Button getBtnGemZetten() {
        return btnGemZetten;
    }

    Button getBtnGemTijdZet() {
        return btnGemTijdZet;
    }

    Button getBtnTotaalScore() {
        return btnTotaalScore;
    }

    ListView<String> getListview() {
        return listView;
    }
}
