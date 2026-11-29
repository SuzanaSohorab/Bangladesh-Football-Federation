package Aman;

import com.example.bff_management.HelloApplication;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class RefGoal1Controller {

    @FXML private DatePicker filterDatePicker;
    @FXML private ComboBox<String> competitionBox;

    @FXML private TableView<Match> matchTable;
    @FXML private TableColumn<Match, String> idCol;
    @FXML private TableColumn<Match, String> homeCol;
    @FXML private TableColumn<Match, String> awayCol;
    @FXML private TableColumn<Match, String> compCol;
    @FXML private TableColumn<Match, String> statusCol;

    @FXML
    public void initialize() {
        competitionBox.setItems(FXCollections.observableArrayList("All", "League", "Cup"));
        competitionBox.setValue("All");

        idCol.setCellValueFactory(new PropertyValueFactory<>("matchId"));
        homeCol.setCellValueFactory(new PropertyValueFactory<>("homeTeam"));
        awayCol.setCellValueFactory(new PropertyValueFactory<>("awayTeam"));
        compCol.setCellValueFactory(new PropertyValueFactory<>("competition"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        showMatches();
    }

    @FXML
    public void onFilterClick() {
        showMatches();
    }

    @FXML
    public void onResetClick() {
        filterDatePicker.setValue(null);
        competitionBox.setValue("All");
        showMatches();
    }



    private void showMatches() {
        LocalDate date = filterDatePicker.getValue();
        String comp = competitionBox.getValue();
        String myRefId = AmanData.currentReferee.getRefereeId();
        ArrayList<Match> result = new ArrayList<>();

        for (Match m : AmanData.matchList) {
            if (!m.getRefereeId().equals(myRefId)) {
                continue;
            }
            if (date != null && !date.equals(m.getMatchDate())) {
                continue;
            }
            if (comp != null && !comp.equals("All") && !comp.equals(m.getCompetition())) {
                continue;
            }
            result.add(m);
        }

        matchTable.setItems(FXCollections.observableArrayList(result));
    }
}