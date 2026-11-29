package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.AppendableObjectOutputStream;
import com.example.bff_management.suzana_java.suzana_model_class.Budget;
import com.example.bff_management.suzana_java.suzana_model_class.RegisteredTournament;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.util.ArrayList;

public class budgetCreateController
{
    @javafx.fxml.FXML
    private AnchorPane budgetPane;
    @javafx.fxml.FXML
    private TextField budgetIdTF;
    @javafx.fxml.FXML
    private TextField budgetAllocationTF;
    ArrayList<RegisteredTournament> budgetArrayList;
    @javafx.fxml.FXML
    private TableColumn<Budget,String> tournamentIdTC;
    @javafx.fxml.FXML
    private TableColumn <Budget,String>budgetIdTC;
    @javafx.fxml.FXML
    private TableColumn <Budget,Integer> budgetAllocationTC;
    @javafx.fxml.FXML
    private TableView <Budget> budgetTable;
    @javafx.fxml.FXML
    private TextField tournamentIdTF;


    @javafx.fxml.FXML
    public void initialize() {
        budgetAllocationTC.setCellValueFactory(new PropertyValueFactory<Budget,Integer>("budgetAllocation"));
        budgetIdTC.setCellValueFactory(new PropertyValueFactory<Budget,String>("budgetId"));
        tournamentIdTC.setCellValueFactory(new PropertyValueFactory<Budget,String>("tournamentId"));


    }

    @javafx.fxml.FXML

    public void addBudgetToBinFile(ActionEvent actionEvent) {

        Budget budget = new Budget(
                budgetIdTF.getText(),
                tournamentIdTF.getText(),
                Integer.parseInt(budgetAllocationTF.getText())
        );

        try {
            File budgetFile = new File("Budget.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (budgetFile.exists()) {
                fos = new FileOutputStream(budgetFile, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(budgetFile);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(budget);
            oos.close();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Budget created successfully!");
            alert.show();

            budgetIdTF.clear();
            tournamentIdTF.clear();
            budgetAllocationTF.clear();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void loadBudgetInTable(ActionEvent actionEvent) {

        budgetTable.getItems().clear();

        try {
            File budgetFile = new File("Budget.bin");

            FileInputStream fis = new FileInputStream(budgetFile);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    Budget budget = (Budget) ois.readObject();

                    budgetTable.getItems().add(budget);

                } catch (EOFException eof) {
                    break;
                }
            }

            ois.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    public Budget(String budgetId, String tournamentId, int budgetAllocation) {
//        this.budgetId = budgetId;
//        this.tournamentId = tournamentId;
//        this.budgetAllocation = budgetAllocation;
//    }
    };
