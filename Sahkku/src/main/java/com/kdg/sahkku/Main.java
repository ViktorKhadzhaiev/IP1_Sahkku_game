package com.kdg.sahkku;

import com.kdg.sahkku.dao.DatabaseConnection;
import com.kdg.sahkku.dao.InitDatabaseDAO;
import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

//Deze Main klasse erft over van Application.
//Onze nieuwe psvm is nu de overgeërfde start methode
//waarin we een eerste stage (window) meekrijgen.
//Hiermee kunnen we aan de slag.
public class Main extends Application {
    @Override
    public void start(Stage stage) {
        try{
            InitDatabaseDAO initDatabaseDAO = new InitDatabaseDAO();
            initDatabaseDAO.initializeDatabase();
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }

        //view klasse aanmaken
        StartView view = new StartView();
        //model klasse aanmaken
        SahkkuModel model = new SahkkuModel();
        //presenter klasse aanmaken die beide verbindt
        StartPresenter presenter = new StartPresenter(model, view);
        Scene scene = new Scene(view); // We maken een scene object van de Scene klasse en we geven daarvoor de view mee
        stage.setScene(scene); // We koppelen de scene aan een stage (onze eerste stage)
        stage.setTitle("Sáhkku");
        stage.getIcons().add(new Image("/IconGame.png")); // Icon voor een game
        scene.getStylesheets().add("/style.css"); //css styling toevoegen
        stage.setResizable(false);
        stage.show(); // We tonen de stage (er verschijnt een window)
    }
}