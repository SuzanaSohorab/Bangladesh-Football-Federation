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
import java.util.ArrayList;

public class RefGoal3Controller {

    @FXML private TextField remarkField;
    @FXML private Label messageLabel;

    @FXML private TableView<Match> matchTable;
    @FXML private TableColumn<Match, String> idCol;
    @FXML private TableColumn<Match, String> homeCol;
    @FXML private TableColumn<Match, String> awayCol;
    @FXML private TableColumn<Match, String> scoreCol;
    @FXML private TableColumn<Match, String> statusCol;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("matchId"));
        homeCol.setCellValueFactory(new PropertyValueFactory<>("homeTeam"));
        awayCol.setCellValueFactory(new PropertyValueFactory<>("awayTeam"));
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("scoreText"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadMyMatches();
    }

    @FXML
    public void onCompleteClick() {
        Match selected = matchTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a match first.");
            return;
        }

        String remark = remarkField.getText().trim();
        if (remark.equals("")) {
            remark = "Completed normally.";
        }

        selected.setStatus("Completed");
        selected.getEvents().add("Remark: " + remark);

        matchTable.refresh();
        remarkField.setText("");
        messageLabel.setText("Match completed.");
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