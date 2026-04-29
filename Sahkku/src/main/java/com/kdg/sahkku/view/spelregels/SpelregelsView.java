package com.kdg.sahkku.view.spelregels;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;


public class SpelregelsView extends BorderPane {
    private Button btnTerug;
    private Label lblSpelregels;
    private Text txtSpelAttributen;
    private Text txtSpelAttributenText;
    private Text txtVoorStartSpel;
    private Text txtVoorStartSpelText;
    private Text txtVerloopSpel;
    private Text txtVerloopSpelText;
    private Text txtGamemodussen;
    private Text txtGamemodussenText;
    private TextFlow textFlowAttributen;
    private TextFlow textFlowStartSpel;
    private TextFlow textFlowLoopSpel;
    private TextFlow textFlowGamemodussen;
    private ScrollPane scrollSpelregels;

    public SpelregelsView() {
        this.initialiseNodes();
        this.layoutNodes();
    }

    private void initialiseNodes() {
        lblSpelregels = new Label("Spelregels");
        btnTerug = new Button("Terug");
        // spelregels nog niet klaar
        txtSpelAttributen = new Text("Spel Attributen: \n");
        txtSpelAttributenText = new Text("""
                - 2 lange dobbelstenen (met 4 zijden)
                - 7 soldaten per speler (7 mannelijke soldaten en 7 vrouwelijke soldaten)
                - 1 koning
                	-> een pion kan een soldaat of de koning zijn
                - 1 koning chip om duidelijk te maken wie de koning bestuurd
                - 2 barakken (startposities van de soldaten)
                - 1 battlefield (het bord)
                - 1 castle (startpositie van de koning)
                """);

        txtVoorStartSpel = new Text("Voor het start van het spel: \n");
        txtVoorStartSpelText = new Text("""
                -> De speler(s) van het spel geven een naam aan de spelers.
                -> De speler kiest of hij tegen een computer wilt spelen of tegen de andere speler.
                	-> Als de speler tegen een computer wilt spelen moet de speler ook het moeilijkheidsniveau van de computer invoeren.
                -> De speler kiest welke speler als eerste de dobbelstenen mag gooien. (Speler1 = de speler zelf, Speler2 = de andere speler of de computer)
                -> Vervolgens kiest de speler de grootte van het bord (3x15, 3x9 of 3x5). De grootte van het bord bepaald mee hoe lang het spel zal duren.
                -> De speler selecteert daarna welke gamemodus hij wil spelen. De speler heeft keuze uit verovering, king's quest en time run. Meer uitleg over de gamemodussen is verkrijgbaar bij het kiezen van de gamemodussen zelf.
                -> Als laatste kan de speler aanvinken of hij tijdens het spelen van het spel tips wilt ontvangen of niet.
                """);

        txtVerloopSpel = new Text("Verloop van het spel: \n");
        txtVerloopSpelText = new Text("""
                - De speler die start rolt de 2 dobbelstenen. Als er een van de dobbelstenen op 1 valt, dan kan de speler een soldaat activeren. Als de speler met geen enkele dobbelsteen een 1 gooit zullen de gegooide waarden vervallen en zal zijn beurt verlopen. Vervolgens zal de beurt van de andere speler starten. De andere speler zal op zijn beurt de beide dobbelstenen rollen.
                - Dit proces blijft zich herhalen totdat een speler een waarde van 1 gooit.
                - Als een speler een 1 gooit kan hij een soldaat activeren.
                    Als een soldaat geactiveerd wordt, zal die op het bord gezet worden en kan de speler vanaf dan die soldaat vakken voortbewegen op basis van de gerolde waarden.
                    De speler kan een niet geactiveerde soldaat niet bewegen, behalve als de speler een 1 gooit en daarmee de soldaat actief maakt.
                    Als de speler twee keer een 1 heeft gegooid kan de speler 5 verschillende dingen doen namelijk: 2 soldaten activeren, een soldaat activeren en diezelfde soldaat nog een extra vak verder bewegen, een soldaat activeren en een andere soldaat verder bewegen, de waarden aan een geactiveerde soldaat geven om die te bewegen of de waarden aan 2 geactiveerde soldaten geven om die te bewegen.
                    De bewegingsrichting is standaard vooruit. Dit kan veranderen. Hierover later meer uitleg.
                - Als de speler minstens 1 actieve soldaat heeft zullen de gerolde waarden, dat groter dan 1 zijn, niet meer verloren gaan en kan de speler die waarden gebruiken om actieve soldaten vooruit te bewegen.
                    De speler heeft de keuze om dezelfde pion 2 keer te bewegen of (als de speler minstens 2 actieve pionnen heeft) 2 pionnen te bewegen door de waarde van elk individueel dobbelsteen aan een pion te geven.
                - Een soldaat of de koning kan niet landen op een vak als er al een pion van de huidige speler op staat. Het is wel mogelijk om over deze pionnen te springen en de soldaat of koning op een vak na de blokkerende pion te plaatsen. Dit is alleen mogelijk als de speler een waarde heeft gerold dat hoog genoeg is om de vakken tussen de bewegende pion en de blokkerende pion te dichten en vervolgens nog genoeg waarden over heeft om op een vrij vak na de blokkerende pion te landen.
                - In het midden van het spelbord staat de koning. In het begin van het spel behoort de koning nog tot geen enkele speler. De koning is dan inactief.
                    Als een soldaat van een speler perfect op het vak van de inactieve koning land zal de soldaat de koning veroveren. Als een niet geactiveerde koning verovert wordt zal de koning geactiveerd worden en zal de speler die de koning verovert de koning chip ontvangen.
                    De soldaat van de speler zal niet verloren gaan en op hetzelfde vak als de koning blijven staan totdat de soldaat door de speler verplaatst wordt. Dit kan in dezelfde beurt als de verovering of in een andere beurt.
                    De koning kan pas bewogen worden als er geen soldaat op hetzelfde vak staat.
                    Een soldaat kan niet landen op het vak van de koning als de speler die de soldaat beweegt in bezit is van de koning.
                    De speler met de koning chip kan de koning bewegen precies zoals zijn geactiveerde soldaten, maar de koning heeft meer bewegingsmogelijkheden. De koning kan namelijk vooruit en achteruit bewegen. Ook kan de koning naar boven of naar benden bewegen.
                    Als een speler land op de koning terwijl de koning chip in bezit is van de andere speler zal de koning chip doorgegeven worden aan de veroverende speler. Nu kan de veroverende speler de koning bewegen. Hier opnieuw geldt het dat de soldaat dat de koning verovert niet verloren zal gaan en dat de koning pas kan bewegen als de soldaat eerst van zijn vak afgaat.
                 - Als een soldaat perfect land op het vak van een geactiveerde soldaat van de tegenspeler zal die soldaat verovert worden. De veroverde soldaat zal verloren gaan en de veroverende soldaat zal zijn plek innemen.
                    Een soldaat kan een andere niet geactiveerde soldaat niet veroveren. Als de soldaat perfect op het vlak van een niet geactiveerde soldaat zou landen dan verandert de beweegrichting van de bewegende soldaat, waardoor de looprichting van de soldaat verandert en die zijn overige waarde in de tegengestelde richting moet uitlopen.
                    De looprichting van een soldaat kan ook veranderen als de soldaat het einde van het veld bereikt of als de weg versperd wordt door minstens 2 soldaten van de andere speler.
                """);

        txtGamemodussen = new Text("Gamemodussen: \n");
        txtGamemodussenText = new Text("""
                Uitleg voor de verschillende gamemodussen kunnen gevonden worden op het game-instellingen scherm door op de ?-knop te drukken.
                """);

        txtSpelAttributen.getStyleClass().add("spelregelTitel");
        txtVoorStartSpel.getStyleClass().add("spelregelTitel");
        txtVerloopSpel.getStyleClass().add("spelregelTitel");
        txtGamemodussen.getStyleClass().add("spelregelTitel");

        txtSpelAttributenText.getStyleClass().add("spelregel");
        txtVoorStartSpelText.getStyleClass().add("spelregel");
        txtVerloopSpelText.getStyleClass().add("spelregel");
        txtGamemodussenText.getStyleClass().add("spelregel");


        textFlowAttributen = new TextFlow(txtSpelAttributen, txtSpelAttributenText);
        textFlowStartSpel = new TextFlow(txtVoorStartSpel, txtVoorStartSpelText);
        textFlowLoopSpel = new TextFlow(txtVerloopSpel, txtVerloopSpelText);
        textFlowGamemodussen = new TextFlow(txtGamemodussen, txtGamemodussenText);

        scrollSpelregels = new ScrollPane();
    }

    private void layoutNodes() {
        StackPane spelregelsStack = new StackPane();
        spelregelsStack.getChildren().addAll(lblSpelregels, btnTerug);
        spelregelsStack.setPadding(new Insets(10));
        StackPane.setAlignment(this.lblSpelregels, Pos.CENTER);
        StackPane.setAlignment(this.btnTerug, Pos.CENTER_RIGHT);
        this.setTop(spelregelsStack);
        spelregelsStack.getStyleClass().add("header");

        VBox vbox = new VBox();
        vbox.getChildren().addAll(textFlowAttributen, textFlowStartSpel, textFlowLoopSpel, textFlowGamemodussen);

        scrollSpelregels.setContent(vbox);
        scrollSpelregels.setPrefWidth(1000);
        scrollSpelregels.setPrefHeight(750);
        scrollSpelregels.setPadding(new Insets(10));

        VBox spelregelsVBox = new VBox(scrollSpelregels);
        spelregelsVBox.setAlignment(Pos.CENTER);
        spelregelsVBox.setPadding(new Insets(10));
        this.setCenter(spelregelsVBox);

    }

    Button getBtnTerug() {
        return btnTerug;
    }
}
