package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.model.Speler;
import com.kdg.sahkku.model.SpelerType;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;


public class BordPresenter {
    // attributen zijn altijd model en bordView
    private SahkkuModel model;
    private BordView view;
    private Timeline modusTimerTimeline;

    // constructor
    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        startModusTimerAlsNodig();
        updateView();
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
                stopModusTimerAlsNodig();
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


        Speler spelerMetClaim = model.getSpelerMetKoningClaim();
        if (spelerMetClaim == null) {
            view.setKoningStatus("Koning: niemand");
        } else {
            view.setKoningStatus("Koning: " + spelerMetClaim.getSpelerNaam());
        }

        if (model.getHuidigSpel() != null && !model.getHuidigSpel().isGestart()) {
            if (model.getModus() == com.kdg.sahkku.model.Modus.TIME_RUN
                    && model.getHuidigSpel().getGewonnenSpeler() == null
                    && model.isTimerVerlopen()) {
                view.setWinnaarTekst("Gelijkspel");
            } else if (model.getHuidigSpel().getGewonnenSpeler() != null) {
                view.setWinnaarTekst("Winnaar: " + model.getHuidigSpel().getGewonnenSpeler().getSpelerNaam());
            } else {
                view.setWinnaarTekst("Geen winnaar");
            }
        } else {
            view.setWinnaarTekst("Spel bezig");
        }

        if (model.isTimerModus()) {
            view.setTimerTekst("Timer: " + formatteerTimer(model.getResterendeTimerSeconden()));
        } else {
            view.setTimerTekst("");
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

}