package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RemoveSupplierController {
    @FXML private TextField txtSupplierName, txtAddress, txtContactName, txtCatagory;
    @FXML private ComboBox<String> cmbSupplierId;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    public void initialize() {
        // Populate Supplier IDs
        cmbSupplierId.getItems().addAll("SUP-101", "SUP-102");

        // Listener to show supplier info when selected
        cmbSupplierId.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtSupplierName.setText("Global Energy Corp");
                txtContactName.setText("John Doe");
                txtAddress.setText("123 Power St, Dhaka");
                txtCatagory.setText("Electrical");
            }
        });
    }

    @FXML
    public void RemoveSupplier(ActionEvent actionEvent) {
        String id = cmbSupplierId.getValue();
        if (id != null) {
            boolean success = officer.removeSupplier(id);
            if (success) {
                showAlert("Supplier Removed", "Supplier " + id + " was successfully deleted.");
                cmbSupplierId.getSelectionModel().clearSelection();
                txtSupplierName.clear();
            }
        }
    }

    @FXML
    public void BackToMenu(ActionEvent actionEvent) {
        // Scene switching logic
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}