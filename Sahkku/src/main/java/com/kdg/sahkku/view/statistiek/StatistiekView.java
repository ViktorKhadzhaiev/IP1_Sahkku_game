package com.kdg.sahkku.view.statistiek;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class StatistiekView extends BorderPane {
    private Label lblStatistieken;
    private Button btnTerug;
    private Button btnLeaderbord;
    private ComboBox<String> listSpelers;
    private final ObservableList<String> retrieveSpelersList = FXCollections.observableArrayList();
    private Label lblVerovering;
    private Label lblKingsQuest;
    private Label lblTimeRun;

    private Label lblTotalSpellen1, lblGewonnen1, lblVerloren1, lblWinVerlies1, lblGemZetTijd1, lblGemAantalZetten1, lblGemScore1, lblTotaalScore1; // verovering
    private Label lblTotalSpellen2, lblGewonnen2, lblVerloren2, lblWinVerlies2, lblGemZetTijd2, lblGemAantalZetten2, lblGemScore2, lblTotaalScore2; // king's quest
    private Label lblTotalSpellen3, lblGewonnen3, lblVerloren3, lblWinVerlies3, lblGemZetTijd3, lblGemAantalZetten3, lblGemScore3, lblTotaalScore3; // time run



    public StatistiekView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        lblStatistieken = new Label("Statistieken");
        lblVerovering = new Label("verovering");
        lblKingsQuest = new Label("king's quest");
        lblTimeRun = new Label("time run");
        btnTerug = new Button("Terug");
        btnLeaderbord = new Button("Leaderbord");
        listSpelers = new ComboBox<>();
        listSpelers.setItems(retrieveSpelersList);
        listSpelers.setPromptText("Speler: ");

        lblTotalSpellen1 = new Label("totaal spellen: ");
        lblGewonnen1 = new Label("gewonnen: ");
        lblVerloren1 = new Label("verloren: ");
        lblWinVerlies1 = new Label("% win/verlies: ");
        lblGemZetTijd1 = new Label("gem zettijd");
        lblGemAantalZetten1 = new Label("gem aantal zetten");
        lblGemScore1 = new Label("gemiddelde score: ");
        lblTotaalScore1 = new Label("totaal score: ");

        lblTotalSpellen2 = new Label("totaal spellen: ");
        lblGewonnen2 = new Label("gewonnen: ");
        lblVerloren2 = new Label("verloren: ");
        lblWinVerlies2 = new Label("% win/verlies: ");
        lblGemZetTijd2 = new Label("gem zettijd");
        lblGemAantalZetten2 = new Label("gem aantal zetten");
        lblGemScore2 = new Label("gemiddelde score: ");
        lblTotaalScore2 = new Label("totaal score: ");

        lblTotalSpellen3 = new Label("totaal spellen: ");
        lblGewonnen3 = new Label("gewonnen: ");
        lblVerloren3 = new Label("verloren: ");
        lblWinVerlies3 = new Label("% win/verlies: ");
        lblGemZetTijd3 = new Label("gem zettijd");
        lblGemAantalZetten3 = new Label("gem aantal zetten");
        lblGemScore3 = new Label("gemiddelde score: ");
        lblTotaalScore3 = new Label("totaal score: ");
    }

    private void layoutNodes() {
        //TOP
        StackPane spelStatistieken = new StackPane();
        spelStatistieken.getChildren().addAll(this.lblStatistieken, this.btnLeaderbord, this.btnTerug);
        spelStatistieken.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblStatistieken, Pos.CENTER);
        StackPane.setAlignment(this.btnLeaderbord, Pos.TOP_LEFT);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(spelStatistieken);

        // CENTER - speler kiezen
        HBox retrieveSpeler = new HBox(listSpelers);
        retrieveSpeler.setPadding(new Insets(10));
        retrieveSpeler.setSpacing(5);
        retrieveSpeler.setAlignment(Pos.CENTER_LEFT);

        // statistieken
        VBox verovering = new VBox();
        verovering.getChildren().addAll(lblVerovering, lblTotalSpellen1, lblGewonnen1, lblVerloren1, lblWinVerlies1, lblGemZetTijd1, lblGemAantalZetten1, lblGemScore1, lblTotaalScore1);
        verovering.setPadding(new Insets(20));
        verovering.setSpacing(5);

        VBox kingsQuest = new VBox();
        kingsQuest.getChildren().addAll(lblKingsQuest,  lblTotalSpellen2, lblGewonnen2, lblVerloren2, lblWinVerlies2, lblGemZetTijd2, lblGemAantalZetten2, lblGemScore2, lblTotaalScore2);
        kingsQuest.setPadding(new Insets(20));
        kingsQuest.setSpacing(5);
        VBox timeRun = new VBox();
        timeRun.getChildren().addAll(lblTimeRun,  lblTotalSpellen3, lblGewonnen3, lblVerloren3, lblWinVerlies3, lblGemZetTijd3, lblGemAantalZetten3, lblGemScore3, lblTotaalScore3);
        timeRun.setPadding(new Insets(20));
        timeRun.setSpacing(5);

        HBox statistiekenRij = new HBox(verovering, kingsQuest, timeRun);
        statistiekenRij.setSpacing(15);
        statistiekenRij.setPadding(new Insets(10));
        statistiekenRij.setAlignment(Pos.CENTER);

        VBox statistiek = new VBox(retrieveSpeler, statistiekenRij);
        statistiek.setSpacing(20);
        statistiek.setPadding(new Insets(20));

        this.setCenter(statistiek);


        // styling
        spelStatistieken.getStyleClass().add("header");

        verovering.getStyleClass().add("stats-card");
        kingsQuest.getStyleClass().add("stats-card");
        timeRun.getStyleClass().add("stats-card");

        lblVerovering.getStyleClass().add("vetgedrukte-letters");
        lblKingsQuest.getStyleClass().add("vetgedrukte-letters");
        lblTimeRun.getStyleClass().add("vetgedrukte-letters");
    }

    ComboBox<String> getListSpelers() {
        return listSpelers;
    }

    void setSpelers(java.util.List<String> spelers) {
        retrieveSpelersList.setAll(spelers);
    }

    void setVeroveringStatistiek(
            String totaalSpellen,
            String gewonnen,
            String verloren,
            String winVerlies,
            String gemZetTijd,
            String gemAantalZetten,
            String gemScore,
            String totaalScore
    ) {
        lblTotalSpellen1.setText(totaalSpellen);
        lblGewonnen1.setText(gewonnen);
        lblVerloren1.setText(verloren);
        lblWinVerlies1.setText(winVerlies);
        lblGemZetTijd1.setText(gemZetTijd);
        lblGemAantalZetten1.setText(gemAantalZetten);
        lblGemScore1.setText(gemScore);
        lblTotaalScore1.setText(totaalScore);
    }

    void setKingsQuestStatistiek(
            String totaalSpellen,
            String gewonnen,
            String verloren,
            String winVerlies,
            String gemZetTijd,
            String gemAantalZetten,
            String gemScore,
            String totaalScore
    ) {
        lblTotalSpellen2.setText(totaalSpellen);
        lblGewonnen2.setText(gewonnen);
        lblVerloren2.setText(verloren);
        lblWinVerlies2.setText(winVerlies);
        lblGemZetTijd2.setText(gemZetTijd);
        lblGemAantalZetten2.setText(gemAantalZetten);
        lblGemScore2.setText(gemScore);
        lblTotaalScore2.setText(totaalScore);
    }

    void setTimeRunStatistiek(
            String totaalSpellen,
            String gewonnen,
            String verloren,
            String winVerlies,
            String gemZetTijd,
            String gemAantalZetten,
            String gemScore,
            String totaalScore
    ) {
        lblTotalSpellen3.setText(totaalSpellen);
        lblGewonnen3.setText(gewonnen);
        lblVerloren3.setText(verloren);
        lblWinVerlies3.setText(winVerlies);
        lblGemZetTijd3.setText(gemZetTijd);
        lblGemAantalZetten3.setText(gemAantalZetten);
        lblGemScore3.setText(gemScore);
        lblTotaalScore3.setText(totaalScore);
    }

    Button getBtnTerug() {return btnTerug;}
    Button getBtnLeaderbord() {return btnLeaderbord;}
}