package com.kdg.sahkku.view.recentSpel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class RecentSpelView extends VBox {
    private Label lblTitel;
    private Button btnTerug;
    private Button naamP1;
    private Button scoreP1;
    private Button naamP2;
    private Button scoreP2;
    private Button bordgrootte;
    private Button startspeler;
    private Button winnaar;
    private Button spelmodus;
    private Button datum;
    private ListView<String> lijst;

    public RecentSpelView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        lblTitel = new Label("Recente Spellen");
        btnTerug = new Button("Terug");

        naamP1 = new Button("naam speler1");
        scoreP1 = new Button("score");
        naamP2 = new Button("naam speler2");
        scoreP2 = new Button("score");
        bordgrootte = new Button("bordgrootte");
        startspeler = new Button("startspeler");
        winnaar = new Button("winnaar");
        spelmodus = new Button("spelmodus");
        datum = new Button("datum");

        lijst = new ListView<>();
    }

    private void layoutNodes() {
        StackPane titelBalk = new StackPane(lblTitel, btnTerug);
        titelBalk.setPadding(new Insets(10));
        StackPane.setAlignment(lblTitel, Pos.CENTER);
        StackPane.setAlignment(btnTerug, Pos.TOP_RIGHT);
        naamP1.setMinWidth(90);
        naamP2.setMinWidth(90);
        scoreP1.setMinWidth(50);
        scoreP2.setMinWidth(50);
        bordgrootte.setMinWidth(90);
        startspeler.setMinWidth(90);
        winnaar.setMinWidth(90);
        spelmodus.setMinWidth(100);
        datum.setMinWidth(110);

        HBox hbKnoppen = new HBox(naamP1, scoreP1, naamP2, scoreP2, bordgrootte, startspeler, winnaar, spelmodus, datum);

        titelBalk.getStyleClass().add("header");
        this.getChildren().addAll(titelBalk, hbKnoppen, lijst);

        lijst.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                String[] delen = item.split(";");

                Label lblNaamP1 = maakKolomLabel(neemWaarde(delen, 0), 90);
                Label lblScoreP1 = maakKolomLabel(neemWaarde(delen, 1), 50);
                Label lblNaamP2 = maakKolomLabel(neemWaarde(delen, 2), 90);
                Label lblScoreP2 = maakKolomLabel(neemWaarde(delen, 3), 50);
                Label lblBord = maakKolomLabel(neemWaarde(delen, 4), 90);
                Label lblStart = maakKolomLabel(neemWaarde(delen, 5), 90);
                Label lblWinnaar = maakKolomLabel(neemWaarde(delen, 6), 90);
                Label lblModus = maakKolomLabel(neemWaarde(delen, 7), 90);
                Label lblDatum = maakKolomLabel(neemWaarde(delen, 8), 110);

                HBox.setMargin(lblModus, new Insets(0, 0, 0, -30));

                HBox rij = new HBox(
                        lblNaamP1,
                        lblScoreP1,
                        lblNaamP2,
                        lblScoreP2,
                        lblBord,
                        lblStart,
                        lblWinnaar,
                        lblModus,
                        lblDatum
                );
                rij.setSpacing(5);

                setText(null);
                setGraphic(rij);
            }
        });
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

    Button getNaamP1() {
        return naamP1;
    }

    Button getScoreP1() {
        return scoreP1;
    }

    Button getNaamP2() {
        return naamP2;
    }

    Button getScoreP2() {
        return scoreP2;
    }

    Button getBordgrootte() {
        return bordgrootte;
    }

    Button getStartspeler() {
        return startspeler;
    }

    Button getWinnaar() {
        return winnaar;
    }

    Button getSpelmodus() {
        return spelmodus;
    }

    Button getDatum() {
        return datum;
    }

    ListView<String> getLijst() {
        return lijst;
    }
}
