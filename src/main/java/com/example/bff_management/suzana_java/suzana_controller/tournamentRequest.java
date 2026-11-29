package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.suzana_java.suzana_model_class.RegisteredTournament;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.util.ArrayList;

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
    private AnchorPane tournamentRequestScene;
    ArrayList<RegisteredTournament> registeredTournamentArrayList;

    @javafx.fxml.FXML
    public void initialize() {
        registeredTournamentArrayList = new ArrayList<>();
        tournamentIdTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("tournamentID"));
        statusTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("status"));
        venueTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("venue"));
        teamTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("teamName"));



    }

    @javafx.fxml.FXML

    public void approveBTN(ActionEvent actionEvent) {

        updateTournamentStatus("Approved");

    }


    @javafx.fxml.FXML
    public void rejectBTN(ActionEvent actionEvent) {

        updateTournamentStatus("Rejected");
    }


    @javafx.fxml.FXML
    public void loadDataFromRegisteredTournament(ActionEvent actionEvent) {
        tournamentTable.getItems().clear();


        registeredTournamentArrayList.clear();

        try {

            File registeredTournamentFile;
            FileInputStream fis;
            ObjectInputStream ois;

            registeredTournamentFile = new File("RegisteredTournament.bin");

            fis = new FileInputStream(registeredTournamentFile);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    RegisteredTournament rt = (RegisteredTournament) ois.readObject();


                    registeredTournamentArrayList.add(rt);

                    tournamentTable.getItems().add(rt);

                } catch (EOFException eof) {

                    break;
                }
            }

            ois.close();

        } catch (Exception e) {
            e.printStackTrace();
        }




    };
    public void updateTournamentStatus(String newStatus) {

        RegisteredTournament selectedTournament = tournamentTable.getSelectionModel().getSelectedItem();
        selectedTournament.setStatus(newStatus);

        try {

            File registeredTournamentFile = new File("RegisteredTournament.bin");

            if (registeredTournamentFile.exists()) {

                FileOutputStream fos = new FileOutputStream(registeredTournamentFile);

                ObjectOutputStream oos = new ObjectOutputStream(fos);

                for (RegisteredTournament rt : registeredTournamentArrayList) {

                    oos.writeObject(rt);

                }

                oos.close();

                tournamentTable.getItems().clear();

                for (RegisteredTournament rt : registeredTournamentArrayList) {

                    if ("Pending".equals(rt.getStatus())) {
                        tournamentTable.getItems().add(rt);
                    }

                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Tournament " + newStatus + " successfully!");
                alert.show();

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("RegisteredTournament.bin file not found!");
                alert.show();

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML

    public void filterPendingTournament(ActionEvent actionEvent) {

        tournamentTable.getItems().clear();

        for (RegisteredTournament rt : registeredTournamentArrayList) {

            if (rt.getStatus().equals("Pending")) {

                tournamentTable.getItems().add(rt);

            }
        }
    }

    @javafx.fxml.FXML
    public void filterApprovedTournament(ActionEvent actionEvent) {

        tournamentTable.getItems().clear();

        for (RegisteredTournament rt : registeredTournamentArrayList) {

            if (rt.getStatus().equals("Approved")) {

                tournamentTable.getItems().add(rt);

            }
        }
    }
}