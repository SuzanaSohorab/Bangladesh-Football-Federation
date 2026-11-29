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

public class GsGoal2Controller {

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
        teamTable.setItems(FXCollections.observableArrayList(AmanData.teamList));

        teamTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                teamNameField.setText(selected.getTeamName());
                clubInfoField.setText(selected.getClubInfo());
            }
        });
    }

    @FXML
    public void onUpdateClick() {
        Team selected = teamTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a team first.");
            return;
        }

        String newName = teamNameField.getText().trim();
        String newClub = clubInfoField.getText().trim();
        if (newName.equals("")) {
            messageLabel.setText("Team name cannot be empty.");
            return;
        }

        selected.setTeamName(newName);
        selected.setClubInfo(newClub);
        teamTable.refresh();
        messageLabel.setText("Team updated.");
    }


}