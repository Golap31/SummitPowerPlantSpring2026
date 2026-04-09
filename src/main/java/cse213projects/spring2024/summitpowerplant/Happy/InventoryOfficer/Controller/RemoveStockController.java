package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RemoveStockController {
    @FXML private TextField txtStockType, txtThresholdLocation, txtQuantity, txtItemName;
    @FXML private ComboBox<String> cmbStorageLocation, cmbQualityStatus, cmbItemId, cmbSupplierName;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    public void initialize() {
        // 1. Populate the Item ID ComboBox (Mock data - usually fetched from a file/DB)
        cmbItemId.getItems().addAll("ITM-001", "ITM-002", "ITM-003");

        // 2. Add a listener to auto-fill details when an ID is selected
        cmbItemId.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillItemDetails(newValue);
            }
        });
    }

    private void fillItemDetails(String id) {
        // In a real app, you would fetch the item object by ID from the Officer
        // For now, we simulate finding the item
        txtItemName.setText("Sample Turbine Part");
        txtQuantity.setText("50");
        txtStockType.setText("Mechanical");
        txtThresholdLocation.setText("10");
        cmbSupplierName.setValue("PowerGen Ltd");
        cmbStorageLocation.setValue("Warehouse A");
        cmbQualityStatus.setValue("Approved");
    }

    @FXML
    public void DeleteItem(ActionEvent actionEvent) {
        String selectedId = cmbItemId.getValue();
        if (selectedId != null) {
            boolean success = officer.removeStockItem(selectedId);
            if (success) {
                showAlert("Success", "Item " + selectedId + " has been removed.");
                clearFields();
            }
        } else {
            showAlert("Error", "Please select an Item ID first.");
        }
    }

    @FXML
    public void BackToMenu(ActionEvent actionEvent) {
        // Navigation logic to return to Dashboard
        System.out.println("Returning to menu...");
    }

    private void clearFields() {
        txtItemName.clear();
        txtQuantity.clear();
        cmbItemId.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}