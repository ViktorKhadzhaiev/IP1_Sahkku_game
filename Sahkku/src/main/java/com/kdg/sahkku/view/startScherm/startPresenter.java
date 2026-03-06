package com.kdg.sahkku.view.startScherm;

import com.kdg.sahkku.model.SahkkuModel;

public class startPresenter {
    // attributen zijn altijd model en view
    private SahkkuModel model;
    private startView view;

    // constructor
    public startPresenter(SahkkuModel model, startView view) {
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
