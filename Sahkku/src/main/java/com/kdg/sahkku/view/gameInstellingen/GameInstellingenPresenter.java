package com.kdg.sahkku.view.gameInstellingen;

import com.kdg.sahkku.dao.SpelerDAO;
import com.kdg.sahkku.model.*;
import com.kdg.sahkku.view.bord.BordPresenter;
import com.kdg.sahkku.view.bord.BordView;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwPresenter;
import com.kdg.sahkku.view.gameLadenNieuw.GameLadenNieuwView;
import com.kdg.sahkku.view.gamemodus.GamemodusPresenter;
import com.kdg.sahkku.view.gamemodus.GamemodusView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;


public class GameInstellingenPresenter {
    // attributen zijn altijd model en view
    private SahkkuModel model;
    private GameInstellingenView view;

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

                view.getScene().setRoot(gamemodusView);
            }});

        view.getBtnStartSpel().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                if (view.getTfSpeler1().getText().trim().isEmpty()) {
                    view.getLblValidatieMelding().setText("Naam van speler 1 mag niet leeg zijn!");
                    return;
                }

                if (view.getTfSpeler2().getText().trim().isEmpty()) {
                    view.getLblValidatieMelding().setText("Naam van speler 2 mag niet leeg zijn!");
                    return;
                }

                // validatie als er geen tegen computer aangevinkt
                if (!view.getCbTegenComputer().isSelected() && view.getTfSpeler2().getText().trim().isEmpty()) {
                    view.getLblValidatieMelding().setText("Naam van speler 2 mag niet leeg zijn!");
                    return;
                }


                if (view.getGroupStartSpeler().getSelectedToggle() == null) {
                    view.getLblValidatieMelding().setText("Kies een startspeler!");
                    return;
                }

                if (view.getGroupBordGrootte().getSelectedToggle() == null) {
                    view.getLblValidatieMelding().setText("Kies een bordgrootte!");
                    return;
                }

                if (view.getGroupGameModus().getSelectedToggle() == null) {
                    view.getLblValidatieMelding().setText("Kies een gamemodus!");
                    return;
                }

                if (view.getGroupMoeilijkheid().getSelectedToggle() == null) {
                    view.getLblValidatieMelding().setText("Kies een moeilijkheid!");
                    return;
                }

                Speler speler1 = maakSpeler1();
                Speler speler2 = maakSpeler2();

                // naam van spelers opslagen in een databank
                SpelerDAO spelerDAO = new SpelerDAO();
                spelerDAO.create(speler1);
                spelerDAO.create(speler2);


                Speler startSpeler = bepaalStartSpeler(speler1, speler2);
                Grootte bordGrootte = bepaalBordGrootte();
                Modus modus = bepaalModus();
                Moeilijkheidsgraad moeilijkheid = bepaalMoeilijkheid();

                model.startNieuwSpel(speler1, speler2, startSpeler, bordGrootte, modus, moeilijkheid);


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
                } else {
                    view.getTfSpeler2().clear();
                }
            }
        });
        }

    private void updateView() {
// Vult de view met data uit model
    }

    public void addWindowEventHandlers() {
// Window event handlers (anon. inner klassen)
// Koppeling via view.getScene().getWindow()
    }

    private Grootte bepaalBordGrootte() {
        if (view.getBtnBordGrootte1().isSelected()) {
            return Grootte.GROOT;
        } else if (view.getBtnBordGrootte2().isSelected()) {
            return Grootte.NORMAAL;
        } else {
            return Grootte.KLEIN;
        }
    }


    private Modus bepaalModus() {
        if (view.getBtnGameModus1().isSelected()) {
            return Modus.VEROVERING;
        } else if (view.getBtnGameModus2().isSelected()) {
            return Modus.KINGS_QUEST;
        } else {
            return Modus.TIME_RUN;
        }
    }


    private Moeilijkheidsgraad bepaalMoeilijkheid() {
        if (view.getBtnMakkelijk().isSelected()) {
            return Moeilijkheidsgraad.MAKKELIJK;
        } else if (view.getBtnNormaal().isSelected()) {
            return Moeilijkheidsgraad.NORMAAL;
        } else {
            return Moeilijkheidsgraad.MOEILIJK;
        }
    }


    private Speler maakSpeler1() {
        Speler speler = new Speler(view.getTfSpeler1().getText().trim());
        speler.setSpelerType(SpelerType.MENS);
        speler.setSpelerGender(Gender.MANNEN);
        return speler;
    }


    private Speler maakSpeler2() {
        Speler speler;

        if (view.getCbTegenComputer().isSelected()) {
            speler = new Speler("Computer");
            speler.setSpelerType(SpelerType.COMPUTER);
            speler.setMoeillikheidsgraad(bepaalMoeilijkheid());
        } else { // tegen Mens
            speler = new Speler(view.getTfSpeler2().getText().trim());
            speler.setSpelerType(SpelerType.MENS);
        }

        return speler;
    }

    private Speler bepaalStartSpeler(Speler speler1, Speler speler2) {
        if (view.getBtnStartSpeler1().isSelected()) {
            return speler1;
        }
        return speler2;
    }
}
