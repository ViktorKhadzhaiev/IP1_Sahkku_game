package com.kdg.sahkku.view.bord;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class BordView extends BorderPane {
    //bovenste balk
    private Button btnSpelregels;
    private Button btnStoppen;
    private Label lblSahkku;
    //midden
    private ImageView imgSpelbord;
    //speler1
    private Label lblSpeler1;
    private Label lblScoreP1;
    private Label lblTjdP1;
    private ImageView imgDobbelsteenP1_1;
    private ImageView imgDobbelsteenP1_2;
    private Button btnDobbelP1;
    //pion speler1
    private ImageView imgPionP1_1;
    private ImageView imgPionP1_2;
    private ImageView imgPionP1_3;
    private ImageView imgPionP1_4;
    private ImageView imgPionP1_5;
    private ImageView imgPionP1_6;
    private ImageView imgPionP1_7;
    private ImageView imgPionP1_8;
    private ImageView imgPionP1_9;
    private ImageView imgPionP1_10;
    private ImageView imgPionP1_11;
    private ImageView imgPionP1_12;
    private ImageView imgPionP1_13;
    private ImageView imgPionP1_14;
    private ImageView imgPionP1_15;
    //speler2
    private Label lblSpeler2;
    private Label lblScoreP2;
    private Label lblTjdP2;
    private ImageView imgDobbelsteenP2_1;
    private ImageView imgDobbelsteenP2_2;
    private Button btnDobbelP2;
    //pionnen speler2
    private ImageView imgPionP2_1;
    private ImageView imgPionP2_2;
    private ImageView imgPionP2_3;
    private ImageView imgPionP2_4;
    private ImageView imgPionP2_5;
    private ImageView imgPionP2_6;
    private ImageView imgPionP2_7;
    private ImageView imgPionP2_8;
    private ImageView imgPionP2_9;
    private ImageView imgPionP2_10;
    private ImageView imgPionP2_11;
    private ImageView imgPionP2_12;
    private ImageView imgPionP2_13;
    private ImageView imgPionP2_14;
    private ImageView imgPionP2_15;
    private ImageView imgKoning;

    public BordView(){
        initialiseNodes();
        layoutNodes();
    }
    private void initialiseNodes(){
        //boven
        btnSpelregels = new Button("Spelregels");
        lblSahkku = new Label("Sáhkku");
        btnStoppen = new Button("Opslaan en Stoppen");
        //midden
        imgSpelbord = new ImageView();
        //speler1
        lblSpeler1 = new Label("speler2");
        lblScoreP1 = new Label("Score: ");
        lblTjdP1 = new Label("Tijd: ");
        imgDobbelsteenP1_1 = new ImageView();
        imgDobbelsteenP1_2 = new ImageView();
        btnDobbelP1 = new Button("Dobbel");
        //pionnen speler1
        imgPionP1_1 = new ImageView();
        imgPionP1_2 = new ImageView();
        imgPionP1_3 = new ImageView();
        imgPionP1_4 = new ImageView();
        imgPionP1_5 = new ImageView();
        imgPionP1_6 = new ImageView();
        imgPionP1_7 = new ImageView();
        imgPionP1_8 = new ImageView();
        imgPionP1_9 = new ImageView();
        imgPionP1_10 = new ImageView();
        imgPionP1_11 = new ImageView();
        imgPionP1_12 = new ImageView();
        imgPionP1_13 = new ImageView();
        imgPionP1_14 = new ImageView();
        imgPionP1_15 = new ImageView();
        //speler2
        lblSpeler2 = new Label("speler1");
        lblScoreP2 = new Label("Score: ");
        lblTjdP2 = new Label("Tijd: ");
        imgDobbelsteenP2_1 = new ImageView();
        imgDobbelsteenP2_2 = new ImageView();
        btnDobbelP2 = new Button("Dobbel");
        //pionnen speler2
        imgPionP2_1 = new ImageView();
        imgPionP2_2 = new ImageView();
        imgPionP2_3 = new ImageView();
        imgPionP2_4 = new ImageView();
        imgPionP2_5 = new ImageView();
        imgPionP2_6 = new ImageView();
        imgPionP2_7 = new ImageView();
        imgPionP2_8 = new ImageView();
        imgPionP2_9 = new ImageView();
        imgPionP2_10 = new ImageView();
        imgPionP2_11 = new ImageView();
        imgPionP2_12 = new ImageView();
        imgPionP2_13 = new ImageView();
        imgPionP2_14 = new ImageView();
        imgPionP2_15 = new ImageView();
        //koning
        imgKoning = new ImageView(new Image("File: /koning.png"));
    }
    private void layoutNodes(){
        HBox hbBoven = new HBox(btnSpelregels,lblSahkku,btnStoppen);
        VBox vbSpeler1 = new VBox(lblSpeler1,lblScoreP1,lblTjdP1,imgDobbelsteenP1_1,imgDobbelsteenP1_2,btnDobbelP1);
        VBox vbSpeler2 = new VBox(lblSpeler2,lblScoreP2,lblTjdP2,imgDobbelsteenP2_1,imgDobbelsteenP2_2,btnDobbelP2);
        GridPane gpPionnen = new GridPane();
        //speler1
        gpPionnen.add(imgPionP1_1,1,1);
        gpPionnen.add(imgPionP1_2,2,1);
        gpPionnen.add(imgPionP1_3,3,1);
        gpPionnen.add(imgPionP1_4,4,1);
        gpPionnen.add(imgPionP1_5,5,1);
        gpPionnen.add(imgPionP1_6,6,1);
        gpPionnen.add(imgPionP1_7,7,1);
        gpPionnen.add(imgPionP1_8,8,1);
        gpPionnen.add(imgPionP1_9,9,1);
        gpPionnen.add(imgPionP1_10,10,1);
        gpPionnen.add(imgPionP1_11,11,1);
        gpPionnen.add(imgPionP1_12,12,1);
        gpPionnen.add(imgPionP1_13,13,1);
        gpPionnen.add(imgPionP1_14,14,1);
        gpPionnen.add(imgPionP1_15,15,1);
        //speler2
        gpPionnen.add(imgPionP2_1,1,3);
        gpPionnen.add(imgPionP2_2,2,3);
        gpPionnen.add(imgPionP2_3,3,3);
        gpPionnen.add(imgPionP2_4,4,3);
        gpPionnen.add(imgPionP2_5,5,3);
        gpPionnen.add(imgPionP2_6,6,3);
        gpPionnen.add(imgPionP2_7,7,3);
        gpPionnen.add(imgPionP2_8,8,3);
        gpPionnen.add(imgPionP2_9,9,3);
        gpPionnen.add(imgPionP2_10,10,3);
        gpPionnen.add(imgPionP2_11,11,3);
        gpPionnen.add(imgPionP2_12,12,3);
        gpPionnen.add(imgPionP2_13,13,3);
        gpPionnen.add(imgPionP2_14,14,3);
        gpPionnen.add(imgPionP2_15,15,3);
        //koning
        gpPionnen.add(imgKoning,7,2);

        StackPane spBord = new StackPane(imgSpelbord,gpPionnen);

        this.setTop(hbBoven);
        this.setCenter(spBord);
        this.setLeft(vbSpeler1);
        this.setRight(vbSpeler2);
        //grootte

        //kleur
    }
}
