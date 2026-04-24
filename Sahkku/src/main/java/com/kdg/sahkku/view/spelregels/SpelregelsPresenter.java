package com.kdg.sahkku.view.spelregels;

import com.kdg.sahkku.model.SahkkuModel;
import javafx.stage.Stage;

public class SpelregelsPresenter {
    private final SahkkuModel model;
    private final SpelregelsView view;

    public SpelregelsPresenter(SahkkuModel model, SpelregelsView view) {
        this.view = view;
        this.model = model;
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
