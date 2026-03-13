package com.kdg.sahkku.view.gameLadenNieuw;

import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenPresenter;
import com.kdg.sahkku.view.gameInstellingen.GameInstellingenView;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;

public class GameLadenNieuwPresenter {
    private SahkkuModel sahkkuModel;
    private GameLadenNieuwView gameLadenNieuwView;

    public GameLadenNieuwPresenter(SahkkuModel sahkkuModel, GameLadenNieuwView gameladenNieuwView) {
        this.sahkkuModel = sahkkuModel;
        this.gameLadenNieuwView = gameladenNieuwView;
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        gameLadenNieuwView.getBtnTerug().setOnAction(event ->
        {
            StartView startView = new StartView();
            new StartPresenter(sahkkuModel, startView);
            gameLadenNieuwView.getScene().setRoot(startView);
        });


        gameLadenNieuwView.getBtnNieuwSpel().setOnAction(event -> {
                GameInstellingenView gameInstellingenView = new GameInstellingenView();
                new GameInstellingenPresenter(sahkkuModel, gameInstellingenView);
                gameLadenNieuwView.getScene().setRoot(gameInstellingenView);
        });

        // MOET NOG GELINKT WORDEN MET SPEL_LADEN KLASSE (BESTAAT NU NOG NIET)
//        gameLadenNieuwView.getBtnLadenSpel().setOnAction(event -> {
//
//            }
//        });
    }

    private void updateView() {

    }
}
