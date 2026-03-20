package com.kdg.sahkku.view.gameInstellingen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

// De view klassen erven over van een Pane (kies zelf welke er het beste past)
// Voorlopig gebruiken we Pane
public class GameInstellingenView extends BorderPane {
    // attibuten, deze private!
    private Label lblGameInstellingen;
    private Button btnTerug;
    private Label lblSpeler1;
    private Label lblSpeler2;
    private Label lblStartSpeler;
    private Label lblBordGrootte;
    private Label lblGameModus;
    private Label lblValidatieMelding;
    private TextField tfSpeler1; //naamSpeler1
    private TextField tfSpeler2; //naamSpeler2
    private CheckBox cbTegenComputer;
    private CheckBox cbTipsSpel;
    private ToggleButton btnStartSpeler1;
    private ToggleButton btnStartSpeler2;
    private ToggleButton btnMakkelijk; //moeilijkheidsgraad
    private ToggleButton btnNormaal; //moeilijkheidsgraad
    private ToggleButton btnMoeilijk; //moeilijkheidsgraad
    private ToggleButton btnBordGrootte1; //3x15
    private ToggleButton btnBordGrootte2; //3x8
    private ToggleButton btnBordGrootte3; //3x5
    private ToggleButton btnGameModus1; //verovering
    private ToggleButton btnGameModus2; //king's quest
    private ToggleButton btnGameModus3; //time run
    private ToggleGroup groupMoeilijkheid;
    private ToggleGroup groupStartSpeler;
    private ToggleGroup groupBordGrootte;
    private ToggleGroup groupGameModus;
    private Button btnUitlegGameModus;
    private Button btnStartSpel;

    public GameInstellingenView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        // aanmaken van nodige nodes
        lblGameInstellingen = new Label("Game instellingen");
        btnTerug = new Button("Terug");
        lblSpeler1 = new Label("naam speler 1:");
        tfSpeler1 = new TextField();
        lblSpeler2 = new Label("naam speler 2:");
        tfSpeler2 = new TextField();
        lblStartSpeler = new Label("start speler:");
        lblBordGrootte = new Label("grootte bord:");
        lblGameModus = new Label("gamemodus:");
        lblValidatieMelding = new Label();

        // Moeilijkheidsgraad
        groupMoeilijkheid = new ToggleGroup();
        btnMakkelijk = new ToggleButton("makkelijk");
        btnNormaal = new ToggleButton("normaal");
        btnMoeilijk = new ToggleButton("moeilijk");
        btnMakkelijk.setToggleGroup(groupMoeilijkheid);
        btnNormaal.setToggleGroup(groupMoeilijkheid);
        btnMoeilijk.setToggleGroup(groupMoeilijkheid);

        // Startspeler
        groupStartSpeler = new ToggleGroup();
        btnStartSpeler1 = new ToggleButton("speler 1");
        btnStartSpeler2 = new ToggleButton("speler 2");
        btnStartSpeler1.setToggleGroup(groupStartSpeler);
        btnStartSpeler2.setToggleGroup(groupStartSpeler);

        // Bordgrootte
        groupBordGrootte = new ToggleGroup();
        btnBordGrootte1 = new ToggleButton("3x15");
        btnBordGrootte2 = new ToggleButton("3x9");
        btnBordGrootte3 = new ToggleButton("3x5");
        btnBordGrootte1.setToggleGroup(groupBordGrootte);
        btnBordGrootte2.setToggleGroup(groupBordGrootte);
        btnBordGrootte3.setToggleGroup(groupBordGrootte);

        // Game Modus
        groupGameModus = new ToggleGroup();
        btnGameModus1 = new ToggleButton("verovering");
        btnGameModus2 = new ToggleButton("king's quest");
        btnGameModus3 = new ToggleButton("time run");
        btnGameModus1.setToggleGroup(groupGameModus);
        btnGameModus2.setToggleGroup(groupGameModus);
        btnGameModus3.setToggleGroup(groupGameModus);

        cbTegenComputer = new CheckBox("tegen computer");
        cbTipsSpel = new CheckBox("tips tijdens spel?");
        btnUitlegGameModus = new Button("?");
        btnStartSpel = new Button("Start de aanslag!");
    }

    private void layoutNodes() {
        // positioneren in je Pane met juiste margin, padding, spacing,...

        // Top: Titel in het midden, terugknop rechtsboven.
        StackPane topDingen = new StackPane();
        topDingen.setPadding(new Insets(10));
        topDingen.getChildren().addAll(this.lblGameInstellingen, this.btnTerug);
        StackPane.setAlignment(this.lblGameInstellingen, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.TOP_RIGHT);
        this.setTop(topDingen);

        // Linker-sectie: Alle spelinstellingen verticaal onder elkaar geplaatst.
        HBox hboxMoeilijkheidsgraad = new HBox(btnMakkelijk, btnNormaal, btnMoeilijk);
        hboxMoeilijkheidsgraad.setSpacing(5);
        VBox vboxComputerOpties = new VBox(cbTegenComputer, hboxMoeilijkheidsgraad);
        VBox.setMargin(cbTegenComputer, new Insets(0, 0, 10, 30));
        HBox hboxSpeler1 = new HBox(lblSpeler1, tfSpeler1);
        HBox hboxSpeler2 = new HBox(lblSpeler2, tfSpeler2, vboxComputerOpties);
        VBox vboxMetValidatie = new VBox(hboxSpeler2, lblValidatieMelding);
        VBox.setMargin(lblValidatieMelding, new Insets(-10, 0, 0, 0));
        HBox hboxStartSpeler = new HBox(lblStartSpeler, btnStartSpeler1, btnStartSpeler2);
        hboxStartSpeler.setSpacing(5);
        HBox hboxBordGrootte = new HBox(lblBordGrootte, btnBordGrootte1, btnBordGrootte2, btnBordGrootte3);
        hboxBordGrootte.setSpacing(5);
        HBox hboxGameModus = new HBox(lblGameModus, btnGameModus1, btnGameModus2, btnGameModus3, btnUitlegGameModus);
        hboxGameModus.setSpacing(5);
        VBox vboxSpelers = new VBox(vboxMetValidatie, hboxSpeler1, hboxSpeler2, hboxStartSpeler, hboxBordGrootte, hboxGameModus, cbTipsSpel);
        vboxSpelers.setSpacing(10);
        vboxSpelers.setPadding(new Insets(20));
        this.setLeft(vboxSpelers);

        // Bottom: Gecentreerde startknop onderaan het scherm.
        HBox hboxBottomDingen = new HBox(btnStartSpel);
        hboxBottomDingen.setAlignment(Pos.BOTTOM_CENTER);
        hboxBottomDingen.setPadding(new Insets(10));
        this.setBottom(hboxBottomDingen);

        // CSS toepassen voor styling.
        vboxSpelers.getStyleClass().add("spelers-sectie");
        btnStartSpel.getStyleClass().add("buttons");
        topDingen.getStyleClass().add("header");

    }

    //getters!! => package private
    //bv:  Button getBtnOk(){return btnOk;}


    ToggleButton getBtnGameModus3() {
        return btnGameModus3;
    }

    ToggleButton getBtnGameModus2() {
        return btnGameModus2;
    }

    ToggleButton getBtnGameModus1() {
        return btnGameModus1;
    }

    ToggleButton getBtnBordGrootte3() {
        return btnBordGrootte3;
    }

    ToggleButton getBtnBordGrootte2() {
        return btnBordGrootte2;
    }

    ToggleButton getBtnBordGrootte1() {
        return btnBordGrootte1;
    }

    ToggleButton getBtnMoeilijk() {
        return btnMoeilijk;
    }

    ToggleButton getBtnNormaal() {
        return btnNormaal;
    }

    ToggleButton getBtnMakkelijk() {
        return btnMakkelijk;
    }

    ToggleButton getBtnStartSpeler2() {
        return btnStartSpeler2;
    }

    ToggleButton getBtnStartSpeler1() {
        return btnStartSpeler1;
    }

    ToggleGroup getGroupMoeilijkheid() {
        return groupMoeilijkheid;
    }

    ToggleGroup getGroupStartSpeler() {
        return groupStartSpeler;
    }

    ToggleGroup getGroupBordGrootte() {
        return groupBordGrootte;
    }

    ToggleGroup getGroupGameModus() {
        return groupGameModus;
    }

    Button getBtnTerug() {
        return btnTerug;
    }

    Button getBtnStartSpel() {
        return btnStartSpel;
    }

    Button getBtnUitlegGameModus() {
        return btnUitlegGameModus;
    }

    TextField getTfSpeler1() {
        return tfSpeler1;
    }

    TextField getTfSpeler2() {
        return tfSpeler2;
    }

    Label getLblSpeler1() {
        return lblSpeler1;
    }

    Label getLblSpeler2() {
        return lblSpeler2;
    }

    // validatieMelding
    public void toonValidatieMelding(String validatieMelding) {
        lblValidatieMelding.setText(validatieMelding);
        lblValidatieMelding.setId("validatie-label");
        lblValidatieMelding.setVisible(true);
    }
}
