package com.example.bff_management.suzana_java.suzana_controller;

import com.example.bff_management.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class president_dashboard
{
    @javafx.fxml.FXML
    private BorderPane boarderPane;
    @javafx.fxml.FXML
    private Pane sceneSwitch;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void approveTournamentBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void rejectTournamentBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewFinancialSummary(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void approveTeamRegistrationBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void approveTournamentBudgetBTN(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewTournamentRequest(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.
                getResource("/com/example/bff_management/suzana_fxml/president/tournamentRequest.fxml"));

        Parent root = fxmlLoader.load();

        sceneSwitch.getChildren().clear();
        sceneSwitch.getChildren().add(root);
    }

    @javafx.fxml.FXML
    public void logoutBTN(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.
                getResource("/com/example/bff_management/loginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage= (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Treasurer");
        stage.setScene(scene);
        stage.show();


    }


    @javafx.fxml.FXML
    public void requestTournament(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.
                getResource("/com/example/bff_management/suzana_fxml/treasurer/registeredTournament.fxml"));

        Parent root = fxmlLoader.load();

        sceneSwitch.getChildren().clear();
        sceneSwitch.getChildren().add(root);

    }
}