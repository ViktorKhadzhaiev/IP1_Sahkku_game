package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.model.Speler;
import com.kdg.sahkku.model.SpelerType;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class BordPresenter {
    // attributen zijn altijd model en bordView
    private SahkkuModel model;
    private BordView view;

    // constructor
    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
//        gameSetup();
    }

    private void addEventHandlers() {
        view.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                SpelregelsView srview = new SpelregelsView();
                SpelregelsPresenter rpresenter = new SpelregelsPresenter(model, srview);
                Stage srStage = new Stage();
                srStage.initOwner(view.getScene().getWindow());
                srStage.initModality(Modality.APPLICATION_MODAL);
                srStage.setScene(new Scene(srview));
                srStage.setHeight(250);
                srStage.setWidth(500);
                srStage.setTitle("1- to 100-Sided Dice -- Results");
                srStage.showAndWait();

            }
        });
        view.getBtnStoppen().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                //ToDo: connectie met databank + spel opslaan
            }
        });

        view.getBtnDobbelSpeler1().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if (model.getHuidigSpel().getHuidigeSpeler() != model.getSpeler1()) {
                    return;
                }

                if (model.heeftGedobbeldDezeBeurt()) {
                    return;
                }

                model.gooiDobbelsteen();

                model.setGeselecteerdePion(null);
                model.resetGeselecteerdDoelvak();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);

                if (!model.heeftHuidigeSpelerEenMogelijkeZet()) {
                    view.getLblValidatieTekst().setText("Geen geldige zet mogelijk. Beurt wordt overgeslagen.");

                    model.getHuidigSpel().wisselVanSpeler();
                    model.resetDobbelStatusVoorNieuweBeurt();

                    updateView();
                    return;
                }

                view.getLblValidatieTekst().setText("Kies een pion en daarna een doelvak.");
                updateView();
            }
        });

        view.getBtnDobbelSpeler2().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if (model.getHuidigSpel().getHuidigeSpeler() != model.getSpeler2()) {
                    return;
                }

                if (model.heeftGedobbeldDezeBeurt()) {
                    return;
                }

                model.gooiDobbelsteen();

                model.setGeselecteerdePion(null);
                model.resetGeselecteerdDoelvak();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);

                if (!model.heeftHuidigeSpelerEenMogelijkeZet()) {
                    view.getLblValidatieTekst().setText("Geen geldige zet mogelijk. Beurt wordt overgeslagen.");

                    model.getHuidigSpel().wisselVanSpeler();
                    model.resetDobbelStatusVoorNieuweBeurt();

                    updateView();
                    return;
                }

                view.getLblValidatieTekst().setText("Kies een pion en daarna een doelvak.");
                updateView();
            }
        });

        view.setOnPionClicked(pion -> {
            boolean geselecteerd = model.selecteerPionVanHuidigeSpeler(pion);
            if (geselecteerd) {
                model.resetGeselecteerdDoelvak();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);
                updateView();
            }
        });

        view.setOnVakGekozen(() -> updateView());
    }

//        view.getBtnDobbelP1().setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent actionEvent) {
//                view.getBtnDobbelP1().setDisable(true);
//                int[] worp = model.dobbel();
//                int steen1 = worp[0];
//                int steen2 = worp[1];
//
//                bordView.getImgDobbelsteenP1_1().setImage( switch (steen1){
//                    case 0 -> imgDobbel0;
//                    case 1 -> imgDobbelX;
//                    case 2 -> imgDobbel2;
//                    case 3 -> imgDobbel3;
//                    default -> imgDobbel0;
//                });
//                bordView.getImgDobbelsteenP1_2().setImage( switch (steen2){
//                    case 0 -> imgDobbel0;
//                    case 1 -> imgDobbelX;
//                    case 2 -> imgDobbel2;
//                    case 3 -> imgDobbel3;
//                    default -> imgDobbel0;
//                });
//
//            }
//        });
//        view.getBtnDobbelP2().setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent actionEvent) {
//                view.getBtnDobbelP2().setDisable(true);
//                int[] worp = model.dobbel();
//                int steen1 = worp[0];
//                int steen2 = worp[1];
//
//                view.getImgDobbelsteenP2_1().setImage( switch (steen1){
//                    case 0 -> imgDobbel0;
//                    case 1 -> imgDobbelX;
//                    case 2 -> imgDobbel2;
//                    case 3 -> imgDobbel3;
//                    default -> imgDobbel0;
//                });
//                view.getImgDobbelsteenP2_2().setImage( switch (steen2){
//                    case 0 -> imgDobbel0;
//                    case 1 -> imgDobbelX;
//                    case 2 -> imgDobbel2;
//                    case 3 -> imgDobbel3;
//                    default -> imgDobbel0;
//                });
//            }
//        });
//        int grootte = switch (model.getBordGrootte()){
//            case "GROOT" -> 15;
//            case "NORMAAL" -> 9;
//            case "KLEIN" -> 5;
//            default -> 8;
//        };
//        for (int i = 0; i < grootte; i++) {
//            for (int j = 0; j < 3; j++) {
//                int numi = i;
//                int numj = j;
//                view.getPionnen()[i][j].setOnMouseClicked(new EventHandler<MouseEvent>() {
//                    @Override
//                    public void handle(MouseEvent mouseEvent) {
//                        model.maakZet(numi,numj);
//                        updateView();
//                    }
//                });
//            }
//        }
//    }

//    private void gameSetup(){
//        if(model.getHuidigSpel().getStartSpeler().equals(model.getHuidigSpel().getSpeler1())){
//            view.getBtnDobbelP2().setDisable(true);
//        }
//        view.getImgSpelbord().setImage(new Image(model.getBordgrootteImg()));
//        //foto's pionnen inladen
//        imgKoningWit = new Image((getClass().getResource("/pionnen/wit-koning.png").toExternalForm()));
//        imgLinksWit = new Image((getClass().getResource("/pionnen/wit-links.png").toExternalForm()));
//        imgRechtsWit = new Image((getClass().getResource("/pionnen/wit-rechts.png").toExternalForm()));
//        imgManKoning = new Image((getClass().getResource("/pionnen/man-koning.png").toExternalForm()));
//        imgManLinks = new Image((getClass().getResource("/pionnen/man-links.png").toExternalForm()));
//        imgManRechts = new Image((getClass().getResource("/pionnen/man-rechts.png").toExternalForm()));
//        imgVrouwKoning = new Image((getClass().getResource("/pionnen/vrouw-koning.png").toExternalForm()));
//        imgVrouwLinks = new Image((getClass().getResource("/pionnen/vrouw-links.png").toExternalForm()));
//        imgVrouwRechts = new Image((getClass().getResource("/pionnen/vrouw-rechts.png").toExternalForm()));
//        imgDoorzichtig = new Image((getClass().getResource("/pionnen/doorzichtig.png").toExternalForm()));
//        //dobbelsteen
//        imgDobbel0 = new Image((getClass().getResource("/dobbelsteen0.png").toExternalForm()));
//        imgDobbel2 = new Image((getClass().getResource("/dobbelsteen2.png").toExternalForm()));
//        imgDobbel3 = new Image((getClass().getResource("/dobbelsteen3.png").toExternalForm()));
//        imgDobbelX = new Image((getClass().getResource("/dobbelsteenX.png").toExternalForm()));
//
//        view.getImgDobbelsteenP1_1().setImage(imgDobbel0);
//        view.getImgDobbelsteenP1_2().setImage(imgDobbel0);
//        view.getImgDobbelsteenP2_1().setImage(imgDobbel0);
//        view.getImgDobbelsteenP2_2().setImage(imgDobbel0);
//
//        //pionnen worden geplaatst
//        int grootte = switch (model.getBordGrootte()){
//            case "GROOT" -> 15;
//            case "NORMAAL" -> 9;
//            case "KLEIN" -> 5;
//            default -> 8;
//        };
//        for (int i = 0; i < grootte; i++) {
//            view.getPionnen()[i][0].setImage(imgLinksWit);
//            view.getPionnen()[i][1].setImage(imgKoningWit);
//            view.getPionnen()[i][2].setImage(imgRechtsWit);
//            for (int j = 0; j < 3; j++) {
//                if(grootte == 15){
//                    view.getPionnen()[i][j].setFitWidth(35);
//                    view.getPionnen()[i][j].setFitHeight(35);
//                    view.getGpPionnen().add(bordView.getPionnen()[i][j], i + 1, j+1);
//
//                    view.getImgSpelbord().setFitWidth(600);
//                    view.getImgSpelbord().setFitHeight(150);
//
//                    GridPane.setMargin(view.getPionnen()[i][j],new Insets(7.5,2.3,7.5,2.3));
//
//                    if (i != 7) {
//                        view.getPionnen()[i][1].setImage(imgDoorzichtig);
//                    }
//                }else{
//                    if(grootte == 9){
//                        view.getPionnen()[i][j].setFitWidth(55);
//                        view.getPionnen()[i][j].setFitHeight(55);
//                        view.getGpPionnen().add(view.getPionnen()[i][j], i + 1, j+1);
//
//                        view.getImgSpelbord().setFitWidth(550);
//                        view.getImgSpelbord().setFitHeight(200);
//
//                        GridPane.setMargin(view.getPionnen()[i][j],new Insets(5.5,2.75,5.5,2.75));
//                        if (i != 4) {
//                            view.getPionnen()[i][1].setImage(imgDoorzichtig);
//                        }
//                    }else {
//                        view.getPionnen()[i][j].setFitWidth(75);
//                        view.getPionnen()[i][j].setFitHeight(75);
//                        view.getGpPionnen().add(view.getPionnen()[i][j], i + 1, j+1);
//
//                        view.getImgSpelbord().setFitWidth(550);
//                        view.getImgSpelbord().setFitHeight(275);
//
//                        GridPane.setMargin(view.getPionnen()[i][j],new Insets(7.5,17,7.5,17));
//                        if (i != 2) {
//                            view.getPionnen()[i][1].setImage(imgDoorzichtig);
//                        }
//                    }
//                }
//            }
//
//        }
//    }

    private void updateView() {
        view.getLblSpeler1().setText(model.getSpeler1().getSpelerNaam());
        view.getLblSpeler2().setText(model.getSpeler2().getSpelerNaam());

        view.setScoreSpeler1("Score: " + model.getScoreSpeler1());
        view.setScoreSpeler2("Score: " + model.getScoreSpeler2());

        String imagePad;
        int aantalKolommen;

        switch (model.getBordGrootte()) {
            case KLEIN:
                imagePad = "/SpelBord_KLEIN.png";
                aantalKolommen = 5;
                break;
            case NORMAAL:
                imagePad = "/SpelBord_NORMAAL.png";
                aantalKolommen = 9;
                break;
            case GROOT:
                imagePad = "/SpelBord_GROOT.png";
                aantalKolommen = 15;
                break;
            default:
                imagePad = "/SpelBord_KLEIN.png";
                aantalKolommen = 5;
        }

        view.setBordRaster(aantalKolommen, 3);
        view.setSpelBordAfbeelding(imagePad);


        int worp = model.getLaatsteWorp();
        if (worp == 0) {
            view.setDobbelResultaatTekst("Laatste worp: -");
        } else {
            view.setDobbelResultaatTekst("Laatste worp: " + worp);
        }

        updateDobbelKnoppen();

        view.setTijdSpeler1("Tijd: " + model.getLaatsteBeurtTijdSpeler1() + " sec");
        view.setTijdSpeler2("Tijd: " + model.getLaatsteBeurtTijdSpeler2() + " sec");

        if (model.getGeselecteerdePion() != null
                && view.getGeselecteerdVakRij() >= 0
                && view.getGeselecteerdVakKolom() >= 0) {

            model.setGeselecteerdDoelRij(view.getGeselecteerdVakRij());
            model.setGeselecteerdDoelKolom(view.getGeselecteerdVakKolom());

            if (!model.isGeldigeZet()) {
                view.getLblValidatieTekst().setText("Ongeldige zet!");
            } else {
                model.voerGeselecteerdeZetUit();
                model.stopEnBewaarHuidigeBeurt();

                if (model.getHuidigSpel().isGestart()
                        && model.getHuidigSpel().getGewonnenSpeler() == null) {
                    model.getHuidigSpel().wisselVanSpeler();
                    model.resetDobbelStatusVoorNieuweBeurt();
                    model.startNieuweBeurt();
                }

                model.resetSelectieNaZet();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);
                view.getLblValidatieTekst().setText("");

                updateView();
                return;
            }
        } else {
            view.getLblValidatieTekst().setText("");
        }

        view.tekenPionnen(
                model.getSpeler1().getPionnen(),
                model.getSpeler2().getPionnen(),
                model.getGeselecteerdePion()
        );

        view.tekenKoning(
                model.getKoning(),
                model.getSpeler1().getPionnen(),
                model.getSpeler2().getPionnen()
        );


        if (model.getHuidigSpel().getGewonnenSpeler() != null) {
            view.setWinnaarTekst("Winnaar: " + model.getHuidigSpel().getGewonnenSpeler().getSpelerNaam());
        } else {
            view.setWinnaarTekst("Spel bezig");
        }
    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via bordView.getScene().getWindow()
    }

    private void updateDobbelKnoppen() {
        if (model.getHuidigSpel() == null || !model.getHuidigSpel().isGestart()) {
            view.getBtnDobbelSpeler1().setDisable(true);
            view.getBtnDobbelSpeler2().setDisable(true);
            return;
        }

        Speler huidigeSpeler = model.getHuidigSpel().getHuidigeSpeler();

        boolean speler1AanZet = huidigeSpeler == model.getSpeler1();
        boolean speler2AanZet = huidigeSpeler == model.getSpeler2();

        view.getBtnDobbelSpeler1().setDisable(!speler1AanZet);
        view.getBtnDobbelSpeler2().setDisable(!speler2AanZet);

        // tegen computer logica
        if (model.getSpeler2() != null && model.getSpeler2().getSpelerType() == SpelerType.COMPUTER) {
            view.getBtnDobbelSpeler2().setDisable(true);
        }
    }

    private void verwerkComputerBeurtAlsNodig() {
        if (model.getHuidigSpel() == null) {
            return;
        }

        if (!model.getHuidigSpel().isGestart()) {
            return;
        }

        Speler huidigeSpeler = model.getHuidigSpel().getHuidigeSpeler();

        if (huidigeSpeler == null) {
            return;
        }

        if (huidigeSpeler.getSpelerType() != SpelerType.COMPUTER) {
            return;
        }

        model.gooiDobbelsteen();

        int worp = model.getLaatsteWorp();

        if (worp == 1) {
            boolean geactiveerd = model.activeerEersteBeschikbarePionVanHuidigeSpeler();
            if (!geactiveerd) {
                model.selecteerEersteActievePionAlsNodig();
                model.verplaatsGeselecteerdePionVanHuidigeSpeler(worp);
                model.controleerClaimKoning(model.getGeselecteerdePion());
            }
        } else {
            model.selecteerEersteActievePionAlsNodig();
            model.verplaatsGeselecteerdePionVanHuidigeSpeler(worp);
            model.controleerClaimKoning(model.getGeselecteerdePion());
        }

        boolean spelAfgelopen = model.controleerEnVerwerkWinnaar();
        if (!spelAfgelopen) {
            model.getHuidigSpel().wisselVanSpeler();
        }

        updateView();
    }

}