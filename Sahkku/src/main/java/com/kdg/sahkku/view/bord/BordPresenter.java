package com.kdg.sahkku.view.bord;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.spelregels.SpelregelsPresenter;
import com.kdg.sahkku.view.spelregels.SpelregelsView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BordPresenter {
    // attributen zijn altijd model en view
    private SahkkuModel model;
    private BordView view;

    // constructor
    public BordPresenter(SahkkuModel model, BordView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        gameSetup();
        updateView();

    }

    private void addEventHandlers() {
// Event handlers: roepen methodes aan uit het
// model en zorgen voor een update van de view.
        view.getBtnSpelregels().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                /*
                SpelregelsView srview = new SpelregelsView();
                SpelregelsPresenter rpresenter = new SpelregelsPresenter(model,srview);
                Stage srStage = new Stage();
                srStage.initOwner(view.getScene().getWindow());
                srStage.initModality(Modality.APPLICATION_MODAL);
                srStage.setScene(new Scene(srview));
                srStage.setHeight(250);
                srStage.setWidth(500);
                srStage.setTitle("1- to 100-Sided Dice -- Results");
                srStage.showAndWait();
                */
            }
        });
        view.getBtnStoppen().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                //ToDo: connectie met databank + spel opslaan
            }
        });
        view.getBtnDobbelP1().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                //ToDo: model-spel-beurt-dobbelsteenworp
            }
        });
        view.getBtnDobbelP2().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                //ToDo: model-spel-beurt-dobbelsteenworp
            }
        });
    }

    private void gameSetup(){
        /* ToDo: vindt afbeeldingen
        ToDo: getInstellingen in model
        view.getImgSpelbord().setImage("");

         */
    }
    private void updateView() {
// Vult de view met data uit model


    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via view.getScene().getWindow()
    }
}
