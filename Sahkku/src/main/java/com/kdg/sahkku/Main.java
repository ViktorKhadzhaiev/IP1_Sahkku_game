package com.kdg.sahkku;

import com.kdg.sahkku.dao.InitDatabaseDAO;
import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        try {
            InitDatabaseDAO initDatabaseDAO = new InitDatabaseDAO();
            initDatabaseDAO.initializeDatabase();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        StartView view = new StartView();
        SahkkuModel model = new SahkkuModel();
        StartPresenter presenter = new StartPresenter(model, view);
        Scene scene = new Scene(view);
        stage.setScene(scene);
        presenter.addWindowEventHandlers();
        stage.setTitle("Sáhkku");
        stage.getIcons().add(new Image("/IconGame.png"));
        scene.getStylesheets().add("/style.css");
        stage.setResizable(false);
        stage.show();
    }
}