package com.kdg.sahkku.view.gameLaden;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;

public class GameLadenPresenter {
    private SahkkuModel model;
    private GameLadenView view;

    public GameLadenPresenter(SahkkuModel model, GameLadenView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(e -> {
            GameLadenNieuwView gameLadenNieuwView = new GameLadenNieuwView();
            new GameLadenNieuwPresenter(model, gameLadenNieuwView);
            view.getScene().setRoot(gameLadenNieuwView);
        });
    }

    private void updateView() {
    }

    public void addWindowEventHandlers() {
    }
}
