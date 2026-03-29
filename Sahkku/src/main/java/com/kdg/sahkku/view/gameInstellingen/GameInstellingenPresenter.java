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

                view.getLblValidatieMelding().setText("");

                String naamSpeler1 = view.getTfSpeler1().getText().trim();
                String naamSpeler2 = view.getTfSpeler2().getText().trim();

                if (naamSpeler1.isEmpty()) {
                    view.getLblValidatieMelding().setText("Naam van speler 1 mag niet leeg zijn!");
                    return;
                }

                if (!view.getCbTegenComputer().isSelected() && naamSpeler2.isEmpty()) {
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

                if (view.getCbTegenComputer().isSelected()
                        && view.getGroupMoeilijkheid().getSelectedToggle() == null) {
                    view.getLblValidatieMelding().setText("Kies een moeilijkheid!");
                    return;
                }

                if (!view.getCbTegenComputer().isSelected()
                        && naamSpeler1.equalsIgnoreCase(naamSpeler2)) {
                    view.getLblValidatieMelding().setText("Speler 1 en speler 2 mogen niet dezelfde naam hebben!");
                    return;
                }

                SpelerDAO spelerDAO = new SpelerDAO();

                if (spelerDAO.controleerUniekeNamen(naamSpeler1)) {
                    view.getLblValidatieMelding().setText("Naam van speler 1 bestaat al in de databank! Kies een andere!");
                    return;
                }

                if (!naamSpeler2.equalsIgnoreCase("Computer")
                        && !view.getCbTegenComputer().isSelected()
                        && spelerDAO.controleerUniekeNamen(naamSpeler2)) {
                    view.getLblValidatieMelding().setText("Naam van speler 2 bestaat al in de databank! Kies een andere!");
                    return;
                }

                Speler speler1 = maakSpeler1();
                Speler speler2 = maakSpeler2();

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
        String spelerNaam1 = view.getTfSpeler1().getText().trim();
        spelerNaam1 = spelerNaam1.substring(0, 1).toUpperCase() + spelerNaam1.substring(1).toLowerCase();

        Speler speler = new Speler(spelerNaam1);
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
            String spelerNaam2 = view.getTfSpeler2().getText().trim();
            spelerNaam2 = spelerNaam2.substring(0, 1).toUpperCase() + spelerNaam2.substring(1).toLowerCase();

            speler = new Speler(spelerNaam2);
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
