package Aman;

import com.example.bff_management.HelloApplication;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class GsGoal1Controller {

    @FXML private TextField teamNameField;
    @FXML private TextField clubInfoField;
    @FXML private Label messageLabel;

    @FXML private TableView<Team> teamTable;
    @FXML private TableColumn<Team, String> idCol;
    @FXML private TableColumn<Team, String> nameCol;
    @FXML private TableColumn<Team, String> clubCol;
    @FXML private TableColumn<Team, String> statusCol;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("teamId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("teamName"));
        clubCol.setCellValueFactory(new PropertyValueFactory<>("clubInfo"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        reloadTable();
    }

    @FXML
    public void onRegisterClick() {
        String name = teamNameField.getText().trim();
        String club = clubInfoField.getText().trim();

        if (name.equals("")) {
            messageLabel.setText("Enter team name.");
            return;
        }

        String id = "T-" + (AmanData.teamList.size() + 1);
        Team newTeam = new Team(id, name, club, "Registered");
        AmanData.teamList.add(newTeam);

        reloadTable();
        teamNameField.setText("");
        clubInfoField.setText("");
        messageLabel.setText("Team registered.");
    }


    private void reloadTable() {
        teamTable.setItems(FXCollections.observableArrayList(AmanData.teamList));
        teamTable.refresh();
    }
}