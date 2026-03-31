package com.kdg.sahkku.view.statistiek;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.leaderbord.LeaderbordPresenter;
import com.kdg.sahkku.view.leaderbord.LeaderbordView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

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

                Stage leaderbordStage = new Stage();
                leaderbordStage.setTitle("leaderbord");
                leaderbordStage.getIcons().add(new Image("/IconGame.png")); // Icon voor een game
                leaderbordStage.setResizable(false);

                Scene scene = new Scene(leaderbordView);
                scene.getStylesheets().add("/style.css");

                leaderbordStage.setScene(scene);
                leaderbordStage.showAndWait();
            }
        });
    }

    private void updateView() {
    }

    public void addWindowEventHandlers() {
    }
}
