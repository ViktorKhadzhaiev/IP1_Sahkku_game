package com.kdg.sahkku.view.statistiek;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import com.kdg.sahkku.view.leaderbord.LeaderbordPresenter;
import com.kdg.sahkku.view.leaderbord.LeaderbordView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class StatistiekPresenter {
    private SahkkuModel model;
    private StatistiekView view;

    public StatistiekPresenter(SahkkuModel model, StatistiekView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                StartView startView = new StartView();
                new StartPresenter(model, startView);
                view.getScene().setRoot(startView);
            }
        });
        view.getBtnLeaderbord().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                LeaderbordView leaderbordView = new LeaderbordView();
                new LeaderbordPresenter(model, leaderbordView);
                view.getScene().setRoot(leaderbordView);
            }
        });
    }

    private void updateView() {
    }

    public void addWindowEventHandlers() {
    }
}
