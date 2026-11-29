package Aman;

import com.example.bff_management.HelloApplication;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;

public class GsGoal3Controller {

    @FXML private TextField titleField;
    @FXML private TextArea detailsArea;
    @FXML private DatePicker datePicker;
    @FXML private Label messageLabel;

    @FXML private TableView<Notice> noticeTable;
    @FXML private TableColumn<Notice, String> idCol;
    @FXML private TableColumn<Notice, String> titleCol;
    @FXML private TableColumn<Notice, LocalDate> dateCol;

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());
        idCol.setCellValueFactory(new PropertyValueFactory<>("noticeId"));
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("publishDate"));
        reloadTable();
    }

    @FXML
    public void onPublishClick() {
        String title = titleField.getText().trim();
        String details = detailsArea.getText().trim();
        LocalDate date = datePicker.getValue();

        if (title.equals("")) {
            messageLabel.setText("Enter notice title.");
            return;
        }
        if (date == null) {
            messageLabel.setText("Select a date.");
            return;
        }

        String id = "N-" + (AmanData.noticeList.size() + 1);
        AmanData.noticeList.add(new Notice(id, title, details, date));

        reloadTable();
        titleField.setText("");
        detailsArea.setText("");
        messageLabel.setText("Notice published.");
    }



    private void reloadTable() {
        noticeTable.setItems(FXCollections.observableArrayList(AmanData.noticeList));
        noticeTable.refresh();
    }
}