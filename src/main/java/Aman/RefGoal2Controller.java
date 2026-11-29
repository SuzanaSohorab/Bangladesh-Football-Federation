package Aman;

import com.example.bff_management.HelloApplication;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;

public class RefGoal2Controller {

    @FXML private ComboBox<String> teamSideBox;
    @FXML private TextField playerField;
    @FXML private TextField minuteField;
    @FXML private Label messageLabel;

    @FXML private TableView<Match> matchTable;
    @FXML private TableColumn<Match, String> idCol;
    @FXML private TableColumn<Match, String> homeCol;
    @FXML private TableColumn<Match, String> awayCol;
    @FXML private TableColumn<Match, String> scoreCol;

    @FXML
    public void initialize() {
        teamSideBox.setItems(FXCollections.observableArrayList("Home", "Away"));
        teamSideBox.setValue("Home");

        idCol.setCellValueFactory(new PropertyValueFactory<>("matchId"));
        homeCol.setCellValueFactory(new PropertyValueFactory<>("homeTeam"));
        awayCol.setCellValueFactory(new PropertyValueFactory<>("awayTeam"));
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("scoreText"));

        loadMyMatches();
    }

    @FXML
    public void onSaveGoalClick() {
        Match selected = matchTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a match first.");
            return;
        }

        String player = playerField.getText().trim();
        if (player.equals("")) {
            player = "Player";
        }

        int minute = 0;
        try {
            minute = Integer.parseInt(minuteField.getText().trim());
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter valid minute.");
            return;
        }

        if ("Home".equals(teamSideBox.getValue())) {
            selected.setHomeScore(selected.getHomeScore() + 1);
            selected.getEvents().add(minute + "' Goal - " + player + " (" + selected.getHomeTeam() + ")");
        } else {
            selected.setAwayScore(selected.getAwayScore() + 1);
            selected.getEvents().add(minute + "' Goal - " + player + " (" + selected.getAwayTeam() + ")");
        }

        matchTable.refresh();
        playerField.setText("");
        minuteField.setText("");
        messageLabel.setText("Goal saved.");
    }



    private void loadMyMatches() {
        String myRefId = AmanData.currentReferee.getRefereeId();
        ArrayList<Match> mine = new ArrayList<>();
        for (Match m : AmanData.matchList) {
            if (m.getRefereeId().equals(myRefId)) {
                mine.add(m);
            }
        }
        matchTable.setItems(FXCollections.observableArrayList(mine));
    }
}