package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.suzana_java.suzana_model_class.RegisteredTournament;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class tournamentRequest
{
    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,String>tournamentIdTC;
    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> teamTC;
    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> venueTC;
    @javafx.fxml.FXML
    private TableView <RegisteredTournament>tournamentTable;
    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> statusTC;

    @javafx.fxml.FXML
    public void initialize() {


    }

    @javafx.fxml.FXML
    public void approveBTN(ActionEvent actionEvent) {


    }


    @javafx.fxml.FXML
    public void rejectBTN(ActionEvent actionEvent) {
    }


}