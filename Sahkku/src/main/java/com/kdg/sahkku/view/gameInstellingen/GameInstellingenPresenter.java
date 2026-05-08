package com.kdg.sahkku.view.gameInstellingen;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.bord.BordPresenter;
import com.kdg.sahkku.view.bord.BordView;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import com.kdg.sahkku.view.gamemodus.GamemodusPresenter;
import com.kdg.sahkku.view.gamemodus.GamemodusView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;


public class GameInstellingenPresenter {
    // attributen zijn altijd model en view
    private final SahkkuModel model;
    private final GameInstellingenView view;

    // constructor
    public GameInstellingenPresenter(SahkkuModel model, GameInstellingenView view) {
        this.model = model;
        this.view = view;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
// Koppelt event handlers (anon. inner klassen)
// aan de controls uit de view.
// Event handlers: roepen methodes aan uit het
// model en zorgen voor een update van de view.
        view.getBtnTerug().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                GameLadenNieuwView gameLadenView = new GameLadenNieuwView();
                new GameLadenNieuwPresenter(model, gameLadenView);
                view.getScene().setRoot(gameLadenView);
            }
        });

        view.getBtnUitlegGameModus().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                GamemodusView gamemodusView = new GamemodusView();
                new GamemodusPresenter(model, gamemodusView);

                Stage spelregelStage = new Stage();
                spelregelStage.getIcons().add(new Image("/SpelregelsFoto.png"));
                spelregelStage.setTitle("Spelregels");

                Scene scene = new Scene(gamemodusView);
                scene.getStylesheets().add("/style.css");

                spelregelStage.setScene(scene);
                spelregelStage.showAndWait();
            }});

        view.getBtnStartSpel().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                view.getLblValidatieMelding().setText("");

                String naamSpeler1 = view.getTfSpeler1().getText().trim();
                String naamSpeler2 = view.getTfSpeler2().getText().trim();

                String validatieMelding = model.valideerSpelStart(
                        naamSpeler1,
                        naamSpeler2,
                        view.getCbTegenComputer().isSelected(),
                        view.getGroupStartSpeler().getSelectedToggle() != null,
                        view.getGroupBordGrootte().getSelectedToggle() != null,
                        view.getGroupGameModus().getSelectedToggle() != null,
                        view.getGroupMoeilijkheid().getSelectedToggle() != null
                );

                if (validatieMelding != null) {
                    view.getLblValidatieMelding().setText(validatieMelding);
                    return;
                }

                model.startNieuwSpelVanuitInstellingen(
                        naamSpeler1,
                        naamSpeler2,
                        view.getCbTegenComputer().isSelected(),
                        view.getBtnStartSpeler1().isSelected() ? 1 : 2,
                        view.getBtnBordGrootte1().isSelected() ? 1 : view.getBtnBordGrootte2().isSelected() ? 2 : 3,
                        view.getBtnGameModus1().isSelected() ? 1 : view.getBtnGameModus2().isSelected() ? 2 : 3,
                        view.getBtnMakkelijk().isSelected() ? 1 : view.getBtnNormaal().isSelected() ? 2 : 3
                );

                BordView bordView = new BordView();
                new BordPresenter(model, bordView);
                view.getScene().setRoot(bordView);
                bordView.getScene().getWindow().sizeToScene();
            }
        });

        view.getCbTegenComputer().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                boolean tegenComputer = view.getCbTegenComputer().isSelected();

                view.getTfSpeler2().setDisable(tegenComputer);

                if (tegenComputer) {
                    view.getTfSpeler2().setText("Computer");
                    view.getBtnMakkelijk().setDisable(false);
                    view.getBtnNormaal().setDisable(false);
                    view.getBtnMoeilijk().setDisable(false);
                } else {
                    view.getTfSpeler2().clear();
                    view.getBtnMakkelijk().setDisable(true);
                    view.getBtnNormaal().setDisable(true);
                    view.getBtnMoeilijk().setDisable(true);
                }
            }
        });
        }

    private void updateView() {
// Vult de view met data uit model
        if (!view.getCbTegenComputer().isSelected()) {
            view.getBtnMakkelijk().setDisable(true);
            view.getBtnNormaal().setDisable(true);
            view.getBtnMoeilijk().setDisable(true);
        }
    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via view.getScene().getWindow()
    }
}
