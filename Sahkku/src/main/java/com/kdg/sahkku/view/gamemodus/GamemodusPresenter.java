package com.kdg.sahkku.view.gamemodus;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenPresenter;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenView;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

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
        view.getBtnTerug().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                GameInstellingenView gameInstellingenView = new GameInstellingenView();
                new GameInstellingenPresenter(model, gameInstellingenView);
                view.getScene().setRoot(gameInstellingenView);
            }
        });
    }

    private void updateView() {

    }
}
