package com.kdg.sahkku.view.gamemodus;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenView;

public class GamemodusPresenter {
    private SahkkuModel model;
    private GamemodusView view;

    // constructor
    public GamemodusPresenter(SahkkuModel model, GamemodusView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {

    }

    private void updateView() {

    }
}
