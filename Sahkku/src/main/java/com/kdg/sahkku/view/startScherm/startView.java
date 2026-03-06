package com.kdg.sahkku.view.startScherm;

import javafx.scene.layout.Pane;

// De view klassen erven over van een Pane (kies zelf welke er het beste past)
// Voorlopig gebruiken we Pane
public class startView extends Pane {
    // attibuten, deze private!

    public startView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        // aanmaken van nodige nodes
    }

    private void layoutNodes() {
        // positioneren in je Pane met juiste margin, padding, spacing,...
    }

    //getters!! => package private
    //bv:  Button getBtnOk(){return btnOk;}
}
