
package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.AppendableObjectOutputStream;
import com.example.bff_management.suzana_java.suzana_model_class.RegisteredTournament;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class registeredTournamentController
{
    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,String>teamTC;

    @javafx.fxml.FXML
    private TableColumn <RegisteredTournament,String> venueTC;

    @javafx.fxml.FXML
    private TextField tournamentIdTF;

    @javafx.fxml.FXML
    private TableView <RegisteredTournament>tournamentTable;

    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> statusTC;


    ArrayList<RegisteredTournament> registeredTournamentArrayList;

    @javafx.fxml.FXML
    private TableColumn<RegisteredTournament,String> tournamentIdTC;

    @javafx.fxml.FXML
    private ComboBox<String> statusComboBoxItems;

    @javafx.fxml.FXML
    private ComboBox<String> enterVenueComboBox;

    @javafx.fxml.FXML
    private ComboBox<String> enterTeamComboBox;

    @javafx.fxml.FXML
    private Label messageLable;


    @javafx.fxml.FXML
    public void initialize() {

        registeredTournamentArrayList = new ArrayList<RegisteredTournament>();

        enterTeamComboBox.getItems().addAll("Real Madrid","Barcelona","Argentina","Brazil");
        statusComboBoxItems.getItems().addAll("Pending","Approved");
        enterVenueComboBox.getItems().addAll("A","B","C");

        tournamentIdTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("tournamentID"));
        statusTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("status"));
        venueTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("venue"));
        teamTC.setCellValueFactory(new PropertyValueFactory<RegisteredTournament,String>("teamName"));

    }


    @javafx.fxml.FXML
    public void addTournamentBTN(ActionEvent actionEvent) {

        RegisteredTournament registeredTournament = new RegisteredTournament(
                tournamentIdTF.getText(),
                enterTeamComboBox.getValue(),
                enterVenueComboBox.getValue(),
                statusComboBoxItems.getValue()
        );


        registeredTournamentArrayList.add(registeredTournament);

        try {

            File registeredTournamentFile;
            FileOutputStream fos;
            ObjectOutputStream oos;

            registeredTournamentFile = new File("RegisteredTournament.bin");

            if(registeredTournamentFile.exists()) {

                fos = new FileOutputStream(registeredTournamentFile,true);
                oos = new AppendableObjectOutputStream(fos);

            } else {

                fos = new FileOutputStream(registeredTournamentFile);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(registeredTournament);

            oos.close();

            messageLable.setText("create successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @javafx.fxml.FXML
    public void showTournamentListBTN(ActionEvent actionEvent) {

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

    }
}
