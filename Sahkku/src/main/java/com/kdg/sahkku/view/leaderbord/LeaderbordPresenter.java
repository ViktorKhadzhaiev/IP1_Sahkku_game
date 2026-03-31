package com.kdg.sahkku.view.leaderbord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import com.kdg.sahkku.view.statistiek.StatistiekPresenter;
import com.kdg.sahkku.view.statistiek.StatistiekView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.BorderPane;

public class LeaderbordPresenter {
    private SahkkuModel model;
    private LeaderbordView view;

    // constructor
    public LeaderbordPresenter(SahkkuModel model, LeaderbordView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        //updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                StatistiekView statistiekView = new StatistiekView();
                new StatistiekPresenter(model, statistiekView);
                view.getScene().setRoot(statistiekView);
            }
        });
    }
}
