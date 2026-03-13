package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;

public class BordPresenter {
    // attributen zijn altijd model en view
    private SahkkuModel model;
    private BordView view;

    // constructor
    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
// Koppelt event handlers (anon. inner klassen)
// aan de controls uit de view.
// Event handlers: roepen methodes aan uit het
// model en zorgen voor een update van de view.
    }

    private void updateView() {
// Vult de view met data uit model
    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via view.getScene().getWindow()
    }
}
