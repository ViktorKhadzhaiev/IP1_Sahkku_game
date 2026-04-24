package com.kdg.sahkku.view.recentSpel;

import com.kdg.sahkku.dao.SpelDAO;
import com.kdg.sahkku.dao.LeaderbordDAO;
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

    private boolean naamP1Asc = false;
    private boolean naamP2Asc = false;
    private boolean scoreP1Asc = false;
    private boolean scoreP2Asc = false;
    private boolean bordAsc = false;
    private boolean winAsc = false;
    private boolean startAsc = false;
    private boolean modusAsc = false;
    private boolean datumAsc = false;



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
        view.getNaamP1().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                naamP1Asc = !naamP1Asc;
                toonALert(Alert.AlertType.INFORMATION, "Data zonder naam of score worden verborgen");
                sortSpellen("naamP1",naamP1Asc);
            }
        });
        view.getNaamP2().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                toonALert(Alert.AlertType.INFORMATION, "Data zonder naam of score worden verborgen");
                naamP2Asc = !naamP2Asc;
                sortSpellen("naamP2",naamP2Asc);
            }
        });
        view.getScoreP1().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                toonALert(Alert.AlertType.INFORMATION, "Data zonder naam of score worden verborgen");
                scoreP1Asc = !scoreP1Asc;
                sortSpellen("scoreP1", scoreP1Asc);
            }
        });
        view.getScoreP2().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                toonALert(Alert.AlertType.INFORMATION, "Data zonder naam of score worden verborgen");
                scoreP2Asc = !scoreP2Asc;
                sortSpellen("scoreP2", scoreP2Asc);
            }
        });
        view.getBordgrootte().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                bordAsc = !bordAsc;
                sortSpellen("bordgrootte", bordAsc);
            }
        });
        view.getWinnaar().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                winAsc = !winAsc;
                sortSpellen("winnaar", winAsc);
            }
        });
        view.getStartspeler().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                startAsc = !startAsc;
                sortSpellen("startspeler", startAsc);
            }
        });
        view.getSpelmodus().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                modusAsc = !modusAsc;
                sortSpellen("modus", modusAsc);
            }
        });
        view.getDatum().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                datumAsc = !datumAsc;
                sortSpellen("datum", datumAsc);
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

    private void sortSpellen(String sorteren, boolean asc) {
        SpelDAO dao = new SpelDAO();
        try {
            if(!spellen.isEmpty()){
                spellen.clear();
            }
            spellen = dao.retreiveAllSorted(sorteren, asc);
            ObservableList<String> observableList = FXCollections.observableArrayList(spellen);
            view.getLijst().setItems(observableList);
        }catch (SQLException e){
            toonALert(Alert.AlertType.ERROR,e.getMessage());
        }
    }
}
