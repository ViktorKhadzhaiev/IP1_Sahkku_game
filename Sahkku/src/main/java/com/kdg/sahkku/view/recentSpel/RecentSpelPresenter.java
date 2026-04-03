package com.kdg.sahkku.view.recentSpel;

import com.kdg.sahkku.dao.SpelDAO;
import com.kdg.sahkku.dao.leaderbordDAO;
import com.kdg.sahkku.model.Leaderbord;
import com.kdg.sahkku.model.SahkkuModel;
import com.kdg.sahkku.model.Sorteren;
import com.kdg.sahkku.view.startScherm.StartPresenter;
import com.kdg.sahkku.view.startScherm.StartView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class RecentSpelPresenter {
    private SahkkuModel model;
    private RecentSpelView view;
    private List<String> spellen;

    public RecentSpelPresenter(SahkkuModel model, RecentSpelView view) {
        this.model = model;
        this.view = view;
        spellen = new ArrayList<>();
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers(){
        view.getBtnTerug().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                StartView startView = new StartView();
                new StartPresenter(model, startView);

                view.getScene().setRoot(startView);
                startView.getScene().getWindow().sizeToScene();
            }
        });
    }
    private void updateView(){
        if(model.isDatabankBeschikbaar()){
            getSpellen();


        }else{
            toonALert(Alert.AlertType.ERROR, "Er ging iets mis met de databank");
        }
    }

    private void toonALert(Alert.AlertType type,String bericht){
        Alert a = new Alert(type);
        a.setTitle(type.name());
        a.setHeaderText(bericht);

    }
    private void getSpellen() {
        SpelDAO dao = new SpelDAO();

        try{
            if(!spellen.isEmpty()){
                spellen.clear();
            }
            spellen = dao.retreiveAll();
            ObservableList<String> observableList = FXCollections.observableArrayList(spellen);
            view.getLijst().setItems(observableList);

        }catch (SQLException e){
            toonALert(Alert.AlertType.ERROR,e.getMessage());
        }


    }

    private void sortSpellen(Sorteren sorteren) {
        /*switch (sorteren) {
            case Naam -> ;
            case null, default -> throw new RuntimeException("Sort Option for leaderboard unknown.");
        }*/
    }
}
