package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.Gender;
import com.kdg.sahkku.model.Pion;
import com.kdg.sahkku.model.PionType;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;
import java.util.function.Consumer;

public class BordView extends BorderPane {
    private Label lblSahkku;
    private Label lblSpeler1;
    private Label lblSpeler2;
    private Label lblTijdSpeler1;
    private Label lblTijdSpeler2;
    private Label lblHuidigeSpeler;
    private ImageView imgDobbelsteen;
    private Label lblKoningStatus;
    private Label lblWinnaar;
    private Label lblValidatieTekst;
    private Label lblScoreSpeler1;
    private Label lblScoreSpeler2;
    private Label lblTimer;
    private Button btnSpelregels;
    private Button btnStoppen;
    private Button btnDobbelSpeler1;
    private Button btnDobbelSpeler2;
    private Image imgSpelBord;
    private ImageView imgViewSpelBord;
    private Pane bordPane;
    private StackPane spelBordContainer;
    private Consumer<Pion> onPionClicked;
    private Runnable onVakGekozen;
    private int geselecteerdVakRij = -1;
    private int geselecteerdVakKolom = -1;
    private int aantalKolommen = 9;
    private int aantalRijen = 3;


    public BordView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        btnSpelregels = new Button("Spelregels");
        lblSahkku = new Label("Sáhkku");
        btnStoppen = new Button("Opslaan/pauzeren en stoppen");
        lblSpeler1 = new Label("speler2");
        lblScoreSpeler1 = new Label("Score: 0");
        lblTijdSpeler1 = new Label("Tijd: 0 sec");
        btnDobbelSpeler1 = new Button("Dobbel");
        lblSpeler2 = new Label("speler1");
        lblScoreSpeler2 = new Label("Score: 0");
        lblTijdSpeler2 = new Label("Tijd: 0 sec");
        btnDobbelSpeler2 = new Button("Dobbel");
        imgViewSpelBord = new ImageView(imgSpelBord);
        lblWinnaar = new Label("Spel bezig");
        lblValidatieTekst = new Label();
        spelBordContainer = new StackPane();
        bordPane = new Pane();
        imgDobbelsteen = new ImageView();
        imgDobbelsteen.setFitWidth(110);
        imgDobbelsteen.setFitHeight(40);
        lblKoningStatus = new Label("Koning: niemand");
        lblTimer = new Label("Timer: ");
        lblHuidigeSpeler = new Label("Huidige speler: ");
    }

    private void layoutNodes() {
        StackPane header = new StackPane();
        header.setPadding(new Insets(10));
        header.getChildren().addAll(this.lblSahkku, this.btnStoppen, this.btnSpelregels);
        StackPane.setAlignment(this.lblSahkku, Pos.CENTER);
        StackPane.setAlignment(this.btnStoppen, Pos.TOP_RIGHT);
        StackPane.setAlignment(this.btnSpelregels, Pos.TOP_LEFT);
        this.setTop(header);
        header.getStyleClass().add("header");

        VBox vboxContainerSpeler1 = new VBox(
                lblSpeler1,
                lblScoreSpeler1,
                lblTijdSpeler1,
                btnDobbelSpeler1
        );
        vboxContainerSpeler1.setPadding(new Insets(30));
        btnDobbelSpeler1.setPrefWidth(100);
        btnDobbelSpeler1.getStyleClass().add("dobbel-buttons");

        VBox vboxContainerSpeler2 = new VBox(
                lblSpeler2,
                lblScoreSpeler2,
                lblTijdSpeler2,
                btnDobbelSpeler2
        );
        vboxContainerSpeler2.setPadding(new Insets(30));
        btnDobbelSpeler2.setPrefWidth(100);
        btnDobbelSpeler2.getStyleClass().add("dobbel-buttons");

        spelBordContainer.getChildren().addAll(imgViewSpelBord, bordPane);
        bordPane.setPickOnBounds(false);

        VBox middenInfo = new VBox(lblValidatieTekst, lblTimer, imgDobbelsteen, spelBordContainer, lblWinnaar);
        middenInfo.setAlignment(Pos.CENTER);
        middenInfo.setSpacing(15);
        middenInfo.setPadding(new Insets(30));

        this.setTop(header);
        this.setCenter(middenInfo);
        this.setLeft(vboxContainerSpeler1);
        this.setRight(vboxContainerSpeler2);
    }

    public void setSpelBordAfbeelding(String imagePad) {
        imgSpelBord = new Image(imagePad);
        imgViewSpelBord.setImage(imgSpelBord);

        bordPane.setPrefWidth(imgSpelBord.getWidth());
        bordPane.setPrefHeight(imgSpelBord.getHeight());
        bordPane.setMinWidth(imgSpelBord.getWidth());
        bordPane.setMinHeight(imgSpelBord.getHeight());
        bordPane.setMaxWidth(imgSpelBord.getWidth());
        bordPane.setMaxHeight(imgSpelBord.getHeight());
    }

    public void tekenPionnen(List<Pion> pionnenSpeler1,
                             List<Pion> pionnenSpeler2,
                             Pion geselecteerdePion,
                             int tipRij,
                             int tipKolom) {

        if (tipRij >= 0 && tipKolom >= 0) {
            tekenTipVak(tipRij, tipKolom);
        }

        if (geselecteerdVakRij >= 0 && geselecteerdVakKolom >= 0) {
            tekenDoelvakSelectie(geselecteerdVakRij, geselecteerdVakKolom);
        }

        tekenPionnenVanSpeler(pionnenSpeler1, true, geselecteerdePion);
        tekenPionnenVanSpeler(pionnenSpeler2, false, geselecteerdePion);
    }

    private void tekenPionnenVanSpeler(List<Pion> pionnen, boolean isSpeler1, Pion geselecteerdePion) {
        if (imgViewSpelBord.getImage() == null) {
            return;
        }

        double bordBreedte = imgViewSpelBord.getImage().getWidth();
        double bordHoogte = imgViewSpelBord.getImage().getHeight();

        double vakBreedte = bordBreedte / aantalKolommen;
        double vakHoogte = bordHoogte / aantalRijen;

        List<Pion> reservePionnen = new java.util.ArrayList<>();

        for (Pion pion : pionnen) {
            if (pion.isUitSpel()) {
                continue;
            }

            if (!pion.isStatus()) {
                reservePionnen.add(pion);
                continue;
            }

            int rij = pion.getRij();
            int kolom = pion.getKolom();

            double centerX = kolom * vakBreedte + vakBreedte / 2;
            double centerY = rij * vakHoogte + vakHoogte / 2;

            tekenPionAfbeelding(pion, isSpeler1, geselecteerdePion, centerX, centerY);
        }

        int maxZichtbareReserve = 5;
        int aantalTeTonen = Math.min(reservePionnen.size(), maxZichtbareReserve);

        for (int i = 0; i < aantalTeTonen; i++) {
            Pion pion = reservePionnen.get(i);

            double centerX;
            double centerY;

            if (isSpeler1) {
                centerX = -25;
                centerY = 40 + i * 45;
            } else {
                centerX = bordBreedte + 25;
                centerY = 40 + i * 45;
            }

            tekenPionAfbeelding(pion, isSpeler1, geselecteerdePion, centerX, centerY);
        }
    }


    private void tekenPionAfbeelding(Pion pion,
                                     boolean isSpeler1,
                                     Pion geselecteerdePion,
                                     double centerX,
                                     double centerY) {
        if (pion == geselecteerdePion) {
            Rectangle selectieKader = new Rectangle(42, 42);
            selectieKader.setFill(Color.TRANSPARENT);
            selectieKader.setStroke(Color.LIMEGREEN);
            selectieKader.setStrokeWidth(3);
            selectieKader.setLayoutX(centerX - 21);
            selectieKader.setLayoutY(centerY - 21);

            bordPane.getChildren().add(selectieKader);
        }

        String imagePad = bepaalAfbeeldingPad(pion, isSpeler1);
        Image image = new Image(getClass().getResourceAsStream(imagePad));
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(36);
        imageView.setFitHeight(36);
        imageView.setLayoutX(centerX - 18);
        imageView.setLayoutY(centerY - 18);

        imageView.setOnMouseClicked(mouseEvent -> {
            if (onPionClicked != null) {
                onPionClicked.accept(pion);
            }
        });

        bordPane.getChildren().add(imageView);
    }

    public void tekenKoning(Pion koning,
                            List<Pion> pionnenSpeler1,
                            List<Pion> pionnenSpeler2,
                            String imagePad,
                            Pion geselecteerdePion) {
        if (koning == null || imgViewSpelBord.getImage() == null) {
            return;
        }

        if (staatErPionOpVak(koning.getRij(), koning.getKolom(), pionnenSpeler1, pionnenSpeler2)) {
            return;
        }

        double bordBreedte = imgViewSpelBord.getImage().getWidth();
        double bordHoogte = imgViewSpelBord.getImage().getHeight();

        double vakBreedte = bordBreedte / aantalKolommen;
        double vakHoogte = bordHoogte / aantalRijen;

        double centerX = koning.getKolom() * vakBreedte + vakBreedte / 2;
        double centerY = koning.getRij() * vakHoogte + vakHoogte / 2;

        if (koning == geselecteerdePion) {
            Rectangle selectieKader = new Rectangle(46, 46);
            selectieKader.setFill(Color.TRANSPARENT);
            selectieKader.setStroke(Color.LIMEGREEN);
            selectieKader.setStrokeWidth(3);
            selectieKader.setLayoutX(centerX - 23);
            selectieKader.setLayoutY(centerY - 23);
            selectieKader.setMouseTransparent(true);
            bordPane.getChildren().add(selectieKader);
        }

        Image image = new Image(getClass().getResourceAsStream(imagePad));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(42);
        imageView.setFitHeight(42);
        imageView.setLayoutX(centerX - 21);
        imageView.setLayoutY(centerY - 21);

        imageView.setOnMouseClicked(mouseEvent -> {
            if (onPionClicked != null) {
                onPionClicked.accept(koning);
            }
        });

        bordPane.getChildren().add(imageView);
    }

    private void tekenTipVak(int rij, int kolom) {
        if (imgViewSpelBord.getImage() == null || rij < 0  || kolom < 0) {
            return;
        }

        double bordBreedte = imgViewSpelBord.getImage().getWidth();
        double bordHoogte = imgViewSpelBord.getImage().getHeight();

        double vakBreedte = bordBreedte / aantalKolommen;
        double vakHoogte = bordHoogte / aantalRijen;

        Rectangle tipKader = new Rectangle(vakBreedte, vakHoogte);
        tipKader.setFill(Color.TRANSPARENT);
        tipKader.setStroke(Color.RED);
        tipKader.setStrokeWidth(3);
        tipKader.setLayoutX(kolom * vakBreedte);
        tipKader.setLayoutY(rij * vakHoogte);
        tipKader.setMouseTransparent(true);

        bordPane.getChildren().add(tipKader);
    }

    private String bepaalAfbeeldingPad(Pion pion, boolean isSpeler1) {
        if (pion.getPionType() == PionType.KONING) {
            return "/pionnen/wit-koning.png";
        }


        if (isSpeler1) {
            if (pion.getLooprichting() == 'L') {
                return "/pionnen/man-links.png";
            } else {
                return "/pionnen/man-rechts.png";
            }
        }

        if (pion.getLooprichting() == 'L') {
            return "/pionnen/vrouw-links.png";
        } else {
            return "/pionnen/vrouw-rechts.png";
        }
    }

    public void tekenKlikbareVakjes(int[] pionnenInHetSpel) {
        bordPane.getChildren().clear();

        int pionnenManInHetSpel = pionnenInHetSpel[0];
        int pionnenVrouwInHetSpel = pionnenInHetSpel[1];

        if (imgViewSpelBord.getImage() == null) {
            return;
        }

        tekenRij(0, pionnenManInHetSpel);
        tekenRij(1, aantalKolommen);
        tekenRij(2, pionnenVrouwInHetSpel);
    }

    private void tekenRij(int rij, int kolommenActief) {
        double bordBreedte = imgViewSpelBord.getImage().getWidth();
        double bordHoogte = imgViewSpelBord.getImage().getHeight();

        double vakBreedte = bordBreedte / aantalKolommen;
        double vakHoogte = bordHoogte / aantalRijen;

        for (int kolom = 0; kolom < aantalKolommen; kolom++) {
            Rectangle klikVak = new Rectangle(vakBreedte, vakHoogte);
            klikVak.setFill(getVakKleur(rij, kolom, kolommenActief));
            klikVak.setLayoutX(kolom * vakBreedte);
            klikVak.setLayoutY(rij * vakHoogte);

            final int gekozenRij = rij;
            final int gekozenKolom = kolom;

            klikVak.setOnMouseClicked(mouseEvent -> {
                geselecteerdVakRij = gekozenRij;
                geselecteerdVakKolom = gekozenKolom;

                if (onVakGekozen != null) {
                    onVakGekozen.run();
                }
            });

            bordPane.getChildren().add(klikVak);
        }
    }

    private Color getVakKleur(int rij, int kolom, int actieveKolommen) {
        Color kleur = Color.TRANSPARENT;

        switch (rij) {
            case 0:
                if (kolom >= actieveKolommen) kleur = Color.SKYBLUE.desaturate();
                break;
            case 2:
                if (aantalKolommen - kolom > actieveKolommen) kleur = Color.SALMON.desaturate();
                break;
        }
        return kleur;
    }

    private void tekenDoelvakSelectie(int rij, int kolom) {
        if (imgViewSpelBord.getImage() == null || rij < 0 || kolom < 0) {
            return;
        }

        double bordBreedte = imgViewSpelBord.getImage().getWidth();
        double bordHoogte = imgViewSpelBord.getImage().getHeight();

        double vakBreedte = bordBreedte / aantalKolommen;
        double vakHoogte = bordHoogte / aantalRijen;

        Rectangle doelKader = new Rectangle(vakBreedte, vakHoogte);
        doelKader.setFill(Color.TRANSPARENT);
        doelKader.setStroke(Color.DEEPSKYBLUE);
        doelKader.setStrokeWidth(3);
        doelKader.setLayoutX(kolom * vakBreedte);
        doelKader.setLayoutY(rij * vakHoogte);
        doelKader.setMouseTransparent(true);

        bordPane.getChildren().add(doelKader);
    }

    private boolean staatErPionOpVak(int rij, int kolom, List<Pion> pionnenSpeler1, List<Pion> pionnenSpeler2) {
        for (Pion pion : pionnenSpeler1) {
            if (pion.isStatus() && pion.getRij() == rij && pion.getKolom() == kolom) {
                return true;
            }
        }

        for (Pion pion : pionnenSpeler2) {
            if (pion.isStatus() && pion.getRij() == rij && pion.getKolom() == kolom) {
                return true;
            }
        }

        return false;
    }

    Button getBtnSpelregels() {
        return btnSpelregels;
    }

    Button getBtnStoppen() {
        return btnStoppen;
    }

    Label getLblSpeler1() {
        return lblSpeler1;
    }

    Label getLblSpeler2() {
        return lblSpeler2;
    }

    void setTijdSpeler1(String tekst) {
        lblTijdSpeler1.setText(tekst);
    }

    void setTijdSpeler2(String tekst) {
        lblTijdSpeler2.setText(tekst);
    }

    void setScoreSpeler1(String tekst) {
        lblScoreSpeler1.setText(tekst);
    }

    void setScoreSpeler2(String tekst) {
        lblScoreSpeler2.setText(tekst);
    }

    void setWinnaarTekst(String tekst) {
        lblWinnaar.setText(tekst);
    }

    void setOnPionClicked(Consumer<Pion> onPionClicked) {
        this.onPionClicked = onPionClicked;
    }

    void setHuidigeSpelerTekst(String tekst) {
        lblHuidigeSpeler.setText(tekst);
    }

    void setOnVakGekozen(Runnable onVakGekozen) {
        this.onVakGekozen = onVakGekozen;
    }

    void setDobbelsteenAfbeelding(String imagePad) {
        Image image = new Image(getClass().getResourceAsStream(imagePad));
        imgDobbelsteen.setImage(image);
    }

    int getGeselecteerdVakRij() {
        return geselecteerdVakRij;
    }

    void setGeselecteerdVakRij(int geselecteerdVakRij) {
        this.geselecteerdVakRij = geselecteerdVakRij;
    }

    int getGeselecteerdVakKolom() {
        return geselecteerdVakKolom;
    }

    void setGeselecteerdVakKolom(int geselecteerdVakKolom) {
        this.geselecteerdVakKolom = geselecteerdVakKolom;
    }

    void setBordRaster(int aantalKolommen, int aantalRijen) {
        this.aantalKolommen = aantalKolommen;
        this.aantalRijen = aantalRijen;
    }

    void setTimerTekst(String tekst) {
        lblTimer.setText(tekst);
    }

    void setKoningStatus(String tekst) {
        lblKoningStatus.setText(tekst);
    }

    Button getBtnSpelRegels() {
        return btnSpelregels;
    }

    Button getBtnOpslaanEnStop() {
        return btnStoppen;
    }

    Button getBtnDobbelSpeler1() {
        return btnDobbelSpeler1;
    }

    Button getBtnDobbelSpeler2() {
        return btnDobbelSpeler2;
    }

    Label getLblValidatieTekst() {
        return lblValidatieTekst;
    }

    ImageView getImgDobbelsteen() {
        return imgDobbelsteen;
    }
}
