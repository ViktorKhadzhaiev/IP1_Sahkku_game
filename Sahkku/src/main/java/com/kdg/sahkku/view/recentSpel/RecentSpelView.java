package com.kdg.sahkku.view.recentSpel;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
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
    private ListView lijst;

    public RecentSpelView(){
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes(){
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

        lijst = new ListView();
    }

    private void layoutNodes(){
        HBox hbTitelBalk = new HBox(lblTitel,btnTerug);
        HBox hbKnoppen  = new HBox(naamP1,scoreP1,naamP2,scoreP2,bordgrootte,startspeler,winnaar,spelmodus,datum);
        this.getChildren().addAll(hbTitelBalk,hbKnoppen,lijst);
    }

    Button getBtnTerug(){return btnTerug; }
    Button getNaamP1(){return naamP1;}
    Button getScoreP1(){return scoreP1; }
    Button getNaamP2(){return naamP2;}
    Button getScoreP2(){return scoreP2;}
    Button getBordgrootte(){return bordgrootte;}
    Button getStartspeler(){return startspeler;}
    Button getWinnaar(){return winnaar;}
    Button getSpelmodus(){return spelmodus;}
    Button getDatum(){return datum;}
    ListView getLijst(){return lijst;}
}
