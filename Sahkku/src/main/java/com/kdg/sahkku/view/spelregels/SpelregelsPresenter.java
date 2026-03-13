package com.kdg.sahkku.view.spelregels;

import com.kdg.sahkku.model.SahkkuModel;
import javafx.stage.Stage;

public class SpelregelsPresenter {
    private SahkkuModel sahkkuModel;
    private SpelregelsView spelregelsView;

    public SpelregelsPresenter(SahkkuModel sahkkuModel, SpelregelsView spelregelsView) {
        this.spelregelsView = spelregelsView;
        this.sahkkuModel = sahkkuModel;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        spelregelsView.getBtnTerug().setOnAction(event -> {
            Stage stage = (Stage) spelregelsView.getScene().getWindow();
            stage.close();
        });
    }

    private void updateView() {

    }
}
