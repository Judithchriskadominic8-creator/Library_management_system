package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddBookController {

    @FXML private TextField txtBookId;
    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private TextField txtYear;
    @FXML private TextField txtQuantity;
    @FXML private Button btnBack;

    @FXML
    public void initialize() {
        cmbCategory.getItems().addAll("Fiction", "Science", "History", "Technology", "Children", "Other");
    }

    @FXML
    private void handleBack() throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/dashboard.fxml"));
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void handleClear() {
        txtBookId.clear();
        txtTitle.clear();
        txtAuthor.clear();
        cmbCategory.setValue(null);
        txtYear.clear();
        txtQuantity.clear();
    }

    @FXML
    private void handleAddBook() {
        if (txtBookId.getText().isEmpty() || txtTitle.getText().isEmpty() ||
                txtAuthor.getText().isEmpty() || cmbCategory.getValue() == null ||
                txtYear.getText().isEmpty() || txtQuantity.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields").show();
        } else {
            new Alert(Alert.AlertType.INFORMATION, "Book added: " + txtTitle.getText()).show();
            handleClear();
        }
    }
}