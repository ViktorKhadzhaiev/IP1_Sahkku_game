package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;


public class BordPresenter {
    private final SahkkuModel model;
    private final BordView view;
    private Timeline modusTimerTimeline;

    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.view = view;
        model.hervatGespeeldeTijd();
        addEventHandlers();
        startSpelTimer();
        updateView();

        Platform.runLater(() -> {
            addWindowEventHandlers();
            verwerkComputerBeurtAlsNodig();
        });
    }

    private void addEventHandlers() {
        view.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                SpelregelsView spelregelsView = new SpelregelsView();
                new SpelregelsPresenter(model, spelregelsView);

                Stage spelregelsStage = new Stage();
                spelregelsStage.getIcons().add(new Image("/IconGame.png"));
                spelregelsStage.setTitle("Spelregels");

                Scene scene = new Scene(spelregelsView);
                scene.getStylesheets().add("/style.css");

                spelregelsStage.initOwner(view.getScene().getWindow());
                spelregelsStage.initModality(Modality.APPLICATION_MODAL);
                spelregelsStage.setHeight(500);
                spelregelsStage.setWidth(750);
                spelregelsStage.setScene(scene);
                spelregelsStage.showAndWait();
            }
        });
        view.getBtnStoppen().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                stopModusTimerAlsNodig();
                model.pauzeerGespeeldeTijd();
                model.slaHuidigSpelOpEnPauzeer();

                StartView startView = new StartView();
                new StartPresenter(model, startView);
                view.getScene().setRoot(startView);
                startView.getScene().getWindow().sizeToScene();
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
                model.resetTipVak();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);

                if (!model.heeftHuidigeSpelerEenMogelijkeZet()) {
                    view.getLblValidatieTekst().setText("Geen geldige zet mogelijk. Beurt wordt overgeslagen.");

                    model.getHuidigSpel().wisselVanSpeler();
                    model.resetDobbelStatusVoorNieuweBeurt();
                    model.startNieuweBeurt();

                    updateView();
                    verwerkComputerBeurtAlsNodig();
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
                model.resetTipVak();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);

                if (!model.heeftHuidigeSpelerEenMogelijkeZet()) {
                    view.getLblValidatieTekst().setText("Geen geldige zet mogelijk. Beurt wordt overgeslagen.");

                    model.getHuidigSpel().wisselVanSpeler();
                    model.resetDobbelStatusVoorNieuweBeurt();
                    model.startNieuweBeurt();

                    updateView();
                    verwerkComputerBeurtAlsNodig();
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
                model.berekenTipVoorGeselecteerdePion();
                view.setGeselecteerdVakRij(-1);
                view.setGeselecteerdVakKolom(-1);
                updateView();
            }
        });

        view.setOnVakGekozen(() -> verwerkGekozenVak());
    }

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

        if (model.getHuidigSpel() != null && model.getHuidigSpel().getHuidigeSpeler() != null) {
            view.setHuidigeSpelerTekst("Huidige speler: " + model.getNaamHuidigeSpeler());
        }

        int worp = model.getLaatsteWorp();
        if (worp == 1) {
            view.setDobbelsteenAfbeelding("/dobbelsteen1.png");
            speelDobbelAnimatie();
        } else if (worp == 2) {
            view.setDobbelsteenAfbeelding("/dobbelsteen2.png");
            speelDobbelAnimatie();
        } else if (worp == 3) {
            view.setDobbelsteenAfbeelding("/dobbelsteen3.png");
            speelDobbelAnimatie();
        } else {
            view.setDobbelsteenAfbeelding("/dobbelsteenX.png");
            speelDobbelAnimatie();
        }

        updateDobbelKnoppen();

        view.setTijdSpeler1("Tijd: " + model.getLaatsteBeurtTijdSpeler1() + " sec");
        view.setTijdSpeler2("Tijd: " + model.getLaatsteBeurtTijdSpeler2() + " sec");

        int[] pionnenInHetSpel = new int[]{model.getAantalGestartePionnen(model.getSpeler1()), model.getAantalGestartePionnen(model.getSpeler2())};
        view.tekenKlikbareVakjes(pionnenInHetSpel);
        view.tekenPionnen(
                model.getSpeler1().getPionnen(),
                model.getSpeler2().getPionnen(),
                model.getGeselecteerdePion(),
                model.getTipRij(),
                model.getTipKolom()
        );

        view.tekenKoning(
                model.getKoning(),
                model.getSpeler1().getPionnen(),
                model.getSpeler2().getPionnen(),
                model.getKoningAfbeeldingPad(),
                model.getGeselecteerdePion()
        );

        view.setKoningStatus(model.getKoningStatusTekst());
        view.setWinnaarTekst(model.getWinnaarTekst());

        if (model.isTimerModus()) {
            view.setTimerTekst("Timer: " + formatteerTimer(model.getResterendeTimerSeconden()));
        } else {
            view.setTimerTekst("");
        }
    }

    public void addWindowEventHandlers() {
        if (view.getScene() == null || view.getScene().getWindow() == null) {
            return;
        }

        view.getScene().getWindow().setOnCloseRequest(event -> {
            stopModusTimerAlsNodig();
            model.pauzeerGespeeldeTijd();
            model.slaHuidigSpelOpEnPauzeer();

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Hierdoor stopt het spel!");
            alert.setContentText("Ben je zeker?");
            alert.setTitle("Opgelet");
            alert.getButtonTypes().clear();
            ButtonType neen = new ButtonType("Neen");
            ButtonType ja = new ButtonType("Ja");
            alert.getButtonTypes().addAll(neen, ja);
            Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
            stage.getIcons().add(new Image("/IconGame.png"));
            alert.showAndWait();

            if (alert.getResult() == null || alert.getResult().equals(neen)) {
                event.consume();
            }
        });
    }

    private void updateDobbelKnoppen() {
        view.getBtnDobbelSpeler1().setDisable(!model.isDobbelKnopSpeler1Actief());
        view.getBtnDobbelSpeler2().setDisable(!model.isDobbelKnopSpeler2Actief());
    }

    private void verwerkComputerBeurtAlsNodig() {
        if (model.getHuidigSpel() == null) {
            return;
        }

        if (!model.getHuidigSpel().isGestart()) {
            return;
        }

        if (model.getHuidigSpel().getGewonnenSpeler() != null) {
            return;
        }

        if (!model.isHuidigeSpelerComputer()) {
            return;
        }

        if (model.heeftGedobbeldDezeBeurt()) {
            return;
        }

        if (model.verwerkComputerBeurt()) {
            updateView();
        }
    }


    private String formatteerTimer(int totaalSeconden) {
        int minuten = totaalSeconden / 60;
        int seconden = totaalSeconden % 60;
        return String.format("%02d:%02d", minuten, seconden);
    }

    private void startModusTimerAlsNodig() {
        if (!model.isTimerModus()) {
            return;
        }

        if (modusTimerTimeline != null) {
            modusTimerTimeline.stop();
        }

        modusTimerTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    model.tickModusTimer();
                    controleerTimerEindeEnStopSpel();
                    updateView();
                })
        );

        modusTimerTimeline.setCycleCount(Timeline.INDEFINITE);
        modusTimerTimeline.play();
    }

    private void startSpelTimer() {
        if (modusTimerTimeline != null) {
            modusTimerTimeline.stop();
        }

        modusTimerTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    model.tickGespeeldeTijd();

                    if (model.isTimerModus()) {
                        model.tickModusTimer();
                        controleerTimerEindeEnStopSpel();
                    }

                    updateView();
                })
        );

        modusTimerTimeline.setCycleCount(Timeline.INDEFINITE);
        modusTimerTimeline.play();
    }

    private void stopModusTimerAlsNodig() {
        if (modusTimerTimeline != null) {
            modusTimerTimeline.stop();
        }
    }

    private void controleerTimerEindeEnStopSpel() {
        if (!model.isTimerModus()) {
            return;
        }

        if (!model.isTimerVerlopen()) {
            return;
        }

        model.verwerkTimerEinde();
        model.pauzeerGespeeldeTijd();
        model.voltooiHuidigSpel();
        stopModusTimerAlsNodig();

        if (model.getModus() == com.kdg.sahkku.model.Modus.TIME_RUN
                && model.getHuidigSpel().getGewonnenSpeler() == null) {
            view.setWinnaarTekst("Gelijkspel");
        } else if (model.getHuidigSpel().getGewonnenSpeler() != null) {
            view.setWinnaarTekst("Winnaar: " + model.getHuidigSpel().getGewonnenSpeler().getSpelerNaam());
        } else {
            view.setWinnaarTekst("Geen winnaar");
        }
    }

    private void verwerkGekozenVak() {
        if (model.getGeselecteerdePion() == null) {
            return;
        }

        if (view.getGeselecteerdVakRij() < 0 || view.getGeselecteerdVakKolom() < 0) {
            return;
        }

        model.setGeselecteerdDoelRij(view.getGeselecteerdVakRij());
        model.setGeselecteerdDoelKolom(view.getGeselecteerdVakKolom());

        if (!model.isGeldigeZet()) {
            view.getLblValidatieTekst().setText("Ongeldige zet!");
            updateView();
            return;
        }

        model.voerGeselecteerdeZetUit();
        model.stopEnBewaarHuidigeBeurt();

        if (model.heeftWinnaar()) {
            model.pauzeerGespeeldeTijd();
            model.voltooiHuidigSpel();
        } else if (model.getHuidigSpel().isGestart()) {
            model.getHuidigSpel().wisselVanSpeler();
            model.resetDobbelStatusVoorNieuweBeurt();
            model.startNieuweBeurt();
        }

        model.resetSelectieNaZet();
        view.setGeselecteerdVakRij(-1);
        view.setGeselecteerdVakKolom(-1);
        view.getLblValidatieTekst().setText("");

        updateView();
        verwerkComputerBeurtAlsNodig();
    }

    private void speelDobbelAnimatie() {
        FadeTransition fade = new FadeTransition(Duration.millis(500), view.getImgDobbelsteen());
        fade.setFromValue(0.2);
        fade.setToValue(1.0);
        fade.play();
    }
}