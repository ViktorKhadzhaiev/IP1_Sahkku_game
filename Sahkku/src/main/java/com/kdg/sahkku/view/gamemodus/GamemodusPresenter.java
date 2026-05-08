package com.kdg.sahkku.view.gamemodus;

import com.kdg.sahkku.model.SahkkuModel;
import javafx.stage.Stage;

public class GamemodusPresenter {
    private final SahkkuModel model;
    private final GamemodusView view;

    // constructor
    public GamemodusPresenter(SahkkuModel model, GamemodusView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(event -> {
            Stage stage = (Stage) view.getScene().getWindow();
            stage.close();
        });
    }

    private void updateView() {

    }
}
