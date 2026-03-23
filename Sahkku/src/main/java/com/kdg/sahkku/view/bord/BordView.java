package com.kdg.sahkku.view.bord;

import javafx.geometry.Pos;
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
    private ImageView imgKoningP1;
    private Label lblScoreP1;
    private Label lblTjdP1;
    private ImageView imgDobbelsteenP1_1;
    private ImageView imgDobbelsteenP1_2;
    private Button btnDobbelP1;
    //speler2
    private Label lblSpeler2;
    private ImageView imgKoningP2;
    private Label lblScoreP2;
    private Label lblTjdP2;
    private ImageView imgDobbelsteenP2_1;
    private ImageView imgDobbelsteenP2_2;
    private Button btnDobbelP2;
    //pionnen
    private ImageView[][] pionnen;
    private GridPane gpPionnen;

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
        imgSpelbord = new ImageView(getClass().getResource("/Spelbord_GROOT.png").toExternalForm());
        //speler1
        lblSpeler1 = new Label("speler2");
        lblScoreP1 = new Label("Score: ");
        imgKoningP1 = new ImageView(getClass().getResource("/koning.png").toExternalForm());
        lblTjdP1 = new Label("Tijd: ");
        imgDobbelsteenP1_1 = new ImageView();
        imgDobbelsteenP1_2 = new ImageView();
        btnDobbelP1 = new Button("Dobbel");
        //speler2
        lblSpeler2 = new Label("speler1");
        imgKoningP2 = new ImageView(new Image(getClass().getResource("/koning.png").toExternalForm()));
        lblScoreP2 = new Label("Score: ");
        lblTjdP2 = new Label("Tijd: ");
        imgDobbelsteenP2_1 = new ImageView();
        imgDobbelsteenP2_2 = new ImageView();
        btnDobbelP2 = new Button("Dobbel");
        //pionnen
        pionnen = new ImageView[15][3];

        for (int i = 0; i < 15; i++) {
            for(int j=0;j<3;j++){
                pionnen[i][j] = new ImageView();
            }
        }
    }
    private void layoutNodes(){
        HBox hbBoven = new HBox(btnSpelregels,lblSahkku,btnStoppen);
        btnStoppen.setAlignment(Pos.CENTER_RIGHT);
        lblSahkku.setAlignment(Pos.CENTER);
        HBox hbtitelSpeler1 = new HBox(lblSpeler1,imgKoningP1);
        imgKoningP1.setFitHeight(30);
        imgKoningP1.setFitWidth(30);
        HBox hbtitelSpeler2 = new HBox(lblSpeler2,imgKoningP2);
        imgKoningP2.setFitHeight(30);
        imgKoningP2.setFitWidth(30);
        VBox vbSpeler1 = new VBox(hbtitelSpeler1,lblScoreP1,lblTjdP1,imgDobbelsteenP1_1,imgDobbelsteenP1_2,btnDobbelP1);
        VBox vbSpeler2 = new VBox(hbtitelSpeler2,lblScoreP2,lblTjdP2,imgDobbelsteenP2_1,imgDobbelsteenP2_2,btnDobbelP2);
        //dobbelstenen
        imgDobbelsteenP1_1.setFitWidth(100);
        imgDobbelsteenP1_1.setFitHeight(30);
        imgDobbelsteenP1_2.setFitWidth(100);
        imgDobbelsteenP1_2.setFitHeight(30);
        imgDobbelsteenP2_1.setFitWidth(100);
        imgDobbelsteenP2_1.setFitHeight(30);
        imgDobbelsteenP2_2.setFitWidth(100);
        imgDobbelsteenP2_2.setFitHeight(30);
        //pionnen
        gpPionnen = new GridPane();
        gpPionnen.setAlignment(Pos.TOP_CENTER);
        gpPionnen.setMaxHeight(250);
        gpPionnen.setMaxWidth(500);
        StackPane spBord = new StackPane(imgSpelbord,gpPionnen);
        spBord.setAlignment(Pos.TOP_CENTER);
        //in pane
        this.setTop(hbBoven);
        this.setCenter(spBord);
        this.setLeft(vbSpeler1);
        this.setRight(vbSpeler2);
    }
    //bovenkant+midden
    Button getBtnSpelregels(){ return btnSpelregels;}
    Button getBtnStoppen(){ return btnStoppen; }
    ImageView getImgSpelbord(){return imgSpelbord;}
    //speler1
    Label getLblSpeler1(){return lblSpeler1;}
    ImageView getImgKoningP1(){return imgKoningP1;}
    Label getLblScoreP1(){return lblScoreP1;}
    Label getLblTjdP1(){return lblTjdP1;}
    ImageView getImgDobbelsteenP1_1(){return imgDobbelsteenP1_1;}
    ImageView getImgDobbelsteenP1_2(){return imgDobbelsteenP1_2;}
    Button getBtnDobbelP1(){return btnDobbelP1;}
    //speler2
    Label getLblSpeler2(){return lblSpeler2;}
    ImageView getImgKoningP2(){return imgKoningP2;}
    Label getLblScoreP2(){return lblScoreP2;}
    Label getLblTjdP2(){return lblTjdP2;}
    ImageView getImgDobbelsteenP2_1(){return imgDobbelsteenP2_1;}
    ImageView getImgDobbelsteenP2_2(){return imgDobbelsteenP2_2;}
    Button getBtnDobbelP2(){return btnDobbelP2;}
    //pionnen
    ImageView[][] getPionnen() { return pionnen; }
    GridPane getGpPionnen(){return this.gpPionnen;}
}
