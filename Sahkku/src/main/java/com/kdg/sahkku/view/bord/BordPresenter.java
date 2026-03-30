package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import com.kdg.sahkku.model.Speler;
import com.kdg.sahkku.model.Grootte;
import com.kdg.sahkku.model.Modus;
import com.kdg.sahkku.model.Moeilijkheidsgraad;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class BordPresenter {
    // attributen zijn altijd model en bordView
    private SahkkuModel model;
    private BordView bordView;
    //foto's worden ingeladen bij gamesetup
    private Image imgKoningWit;
    private Image imgLinksWit;
    private Image imgRechtsWit;
    private Image imgManKoning;
    private Image imgManLinks;
    private Image imgManRechts;
    private Image imgVrouwKoning;
    private Image imgVrouwLinks;
    private Image imgVrouwRechts;
    private Image imgDobbelX;
    private Image imgDobbel0;
    private Image imgDobbel2;
    private Image imgDobbel3;
    private Image imgDoorzichtig;

    private ImageView selectedImage;

    // constructor
    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.bordView = view;
        //testdata
        Speler p1 = new Speler("jeff");
        Speler p2 = new Speler("yip");
        model.startNieuwSpel(p1,p2,p1,Grootte.KLEIN, Modus.KINGS_QUEST, Moeilijkheidsgraad.MAKKELIJK);

        addEventHandlers();
        //updateView();
        gameSetup();
    }

    private void addEventHandlers() {
        bordView.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                SpelregelsView srview = new SpelregelsView();
                SpelregelsPresenter rpresenter = new SpelregelsPresenter(model,srview);
                Stage srStage = new Stage();
                srStage.initOwner(bordView.getScene().getWindow());
                srStage.initModality(Modality.APPLICATION_MODAL);
                srStage.setScene(new Scene(srview));
                srStage.setHeight(250);
                srStage.setWidth(500);
                srStage.setTitle("1- to 100-Sided Dice -- Results");
                srStage.showAndWait();

            }
        });
        bordView.getBtnStoppen().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                //ToDo: connectie met databank + spel opslaan
            }
        });
        bordView.getBtnDobbelP1().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                bordView.getBtnDobbelP1().setDisable(true);
                int[] worp = model.dobbel();
                int steen1 = worp[0];
                int steen2 = worp[1];

                bordView.getImgDobbelsteenP1_1().setImage( switch (steen1){
                    case 0 -> imgDobbel0;
                    case 1 -> imgDobbelX;
                    case 2 -> imgDobbel2;
                    case 3 -> imgDobbel3;
                    default -> imgDobbel0;
                });
                bordView.getImgDobbelsteenP1_2().setImage( switch (steen2){
                    case 0 -> imgDobbel0;
                    case 1 -> imgDobbelX;
                    case 2 -> imgDobbel2;
                    case 3 -> imgDobbel3;
                    default -> imgDobbel0;
                });

            }
        });
        bordView.getBtnDobbelP2().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                bordView.getBtnDobbelP2().setDisable(true);
                int[] worp = model.dobbel();
                int steen1 = worp[0];
                int steen2 = worp[1];

                bordView.getImgDobbelsteenP2_1().setImage( switch (steen1){
                    case 0 -> imgDobbel0;
                    case 1 -> imgDobbelX;
                    case 2 -> imgDobbel2;
                    case 3 -> imgDobbel3;
                    default -> imgDobbel0;
                });
                bordView.getImgDobbelsteenP2_2().setImage( switch (steen2){
                    case 0 -> imgDobbel0;
                    case 1 -> imgDobbelX;
                    case 2 -> imgDobbel2;
                    case 3 -> imgDobbel3;
                    default -> imgDobbel0;
                });
            }
        });
        int grootte = switch (model.getBordGrootte()){
            case "GROOT" -> 15;
            case "NORMAAL" -> 9;
            case "KLEIN" -> 5;
            default -> 8;
        };
        for (int i = 0; i < grootte; i++) {
            for (int j = 0; j < 3; j++) {
                int numi = i;
                int numj = j;
                bordView.getPionnen()[i][j].setOnMouseClicked(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        model.maakZet(numi,numj);
                        updateView();
                    }
                });
            }
        }
    }

    private void gameSetup(){
        if(model.getHuidigSpel().getStartSpeler().equals(model.getHuidigSpel().getSpeler1())){
            bordView.getBtnDobbelP2().setDisable(true);
        }
        bordView.getImgSpelbord().setImage(new Image(model.getBordgrootteImg()));
        //foto's pionnen inladen
        imgKoningWit = new Image((getClass().getResource("/pionnen/wit-koning.png").toExternalForm()));
        imgLinksWit = new Image((getClass().getResource("/pionnen/wit-links.png").toExternalForm()));
        imgRechtsWit = new Image((getClass().getResource("/pionnen/wit-rechts.png").toExternalForm()));
        imgManKoning = new Image((getClass().getResource("/pionnen/man-koning.png").toExternalForm()));
        imgManLinks = new Image((getClass().getResource("/pionnen/man-links.png").toExternalForm()));
        imgManRechts = new Image((getClass().getResource("/pionnen/man-rechts.png").toExternalForm()));
        imgVrouwKoning = new Image((getClass().getResource("/pionnen/vrouw-koning.png").toExternalForm()));
        imgVrouwLinks = new Image((getClass().getResource("/pionnen/vrouw-links.png").toExternalForm()));
        imgVrouwRechts = new Image((getClass().getResource("/pionnen/vrouw-rechts.png").toExternalForm()));
        imgDoorzichtig = new Image((getClass().getResource("/pionnen/doorzichtig.png").toExternalForm()));
        //dobbelsteen
        imgDobbel0 = new Image((getClass().getResource("/dobbelsteen0.png").toExternalForm()));
        imgDobbel2 = new Image((getClass().getResource("/dobbelsteen2.png").toExternalForm()));
        imgDobbel3 = new Image((getClass().getResource("/dobbelsteen3.png").toExternalForm()));
        imgDobbelX = new Image((getClass().getResource("/dobbelsteenX.png").toExternalForm()));

        bordView.getImgDobbelsteenP1_1().setImage(imgDobbel0);
        bordView.getImgDobbelsteenP1_2().setImage(imgDobbel0);
        bordView.getImgDobbelsteenP2_1().setImage(imgDobbel0);
        bordView.getImgDobbelsteenP2_2().setImage(imgDobbel0);

        //pionnen worden geplaatst
        int grootte = switch (model.getBordGrootte()){
            case "GROOT" -> 15;
            case "NORMAAL" -> 9;
            case "KLEIN" -> 5;
            default -> 8;
        };
        for (int i = 0; i < grootte; i++) {
            bordView.getPionnen()[i][0].setImage(imgLinksWit);
            bordView.getPionnen()[i][1].setImage(imgKoningWit);
            bordView.getPionnen()[i][2].setImage(imgRechtsWit);
            for (int j = 0; j < 3; j++) {
                if(grootte == 15){
                    bordView.getPionnen()[i][j].setFitWidth(35);
                    bordView.getPionnen()[i][j].setFitHeight(35);
                    bordView.getGpPionnen().add(bordView.getPionnen()[i][j], i + 1, j+1);

                    bordView.getImgSpelbord().setFitWidth(600);
                    bordView.getImgSpelbord().setFitHeight(150);

                    GridPane.setMargin(bordView.getPionnen()[i][j],new Insets(7.5,2.3,7.5,2.3));

                    if (i != 7) {
                        bordView.getPionnen()[i][1].setImage(imgDoorzichtig);
                    }
                }else{
                    if(grootte == 9){
                        bordView.getPionnen()[i][j].setFitWidth(55);
                        bordView.getPionnen()[i][j].setFitHeight(55);
                        bordView.getGpPionnen().add(bordView.getPionnen()[i][j], i + 1, j+1);

                        bordView.getImgSpelbord().setFitWidth(550);
                        bordView.getImgSpelbord().setFitHeight(200);

                        GridPane.setMargin(bordView.getPionnen()[i][j],new Insets(5.5,2.75,5.5,2.75));
                        if (i != 4) {
                            bordView.getPionnen()[i][1].setImage(imgDoorzichtig);
                        }
                    }else {
                        bordView.getPionnen()[i][j].setFitWidth(75);
                        bordView.getPionnen()[i][j].setFitHeight(75);
                        bordView.getGpPionnen().add(bordView.getPionnen()[i][j], i + 1, j+1);

                        bordView.getImgSpelbord().setFitWidth(550);
                        bordView.getImgSpelbord().setFitHeight(275);

                        GridPane.setMargin(bordView.getPionnen()[i][j],new Insets(7.5,17,7.5,17));
                        if (i != 2) {
                            bordView.getPionnen()[i][1].setImage(imgDoorzichtig);
                        }
                    }
                }
            }

        }
    }
    private void updateView() {
// Vult de bordView met data uit model
        int grootte = switch (model.getBordGrootte()){
            case "GROOT" -> 15;
            case "NORMAAL" -> 9;
            case "KLEIN" -> 5;
            default -> 8;
        };
        for (int i = 0; i < grootte; i++) {
            for (int j = 0; j < 2; j++) {
                ImageView img = bordView.getPionnen()[i][j];
                switch (model.getFotoPion(i,j)){
                    case "man-links" -> img.setImage(imgManLinks);
                    case "man-rechts" -> img.setImage(imgManRechts);
                    case "man-koning" -> img.setImage(imgManKoning);
                    case "vrouw-rechts" -> img.setImage(imgVrouwRechts);
                    case "vrouw-links" -> img.setImage(imgVrouwLinks);
                    case "vrouw-koning" -> img.setImage(imgVrouwKoning);
                    case "wit-links" -> img.setImage(imgLinksWit);
                    case "wit-rechts" -> img.setImage(imgRechtsWit);
                    case "wit-koning" -> img.setImage(imgKoningWit);
                    default -> img.setImage(imgDoorzichtig);
                }
            }
        }


    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via bordView.getScene().getWindow()
    }
}
