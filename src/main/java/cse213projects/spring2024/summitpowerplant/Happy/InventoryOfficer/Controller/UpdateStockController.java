package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class UpdateStockController {
    @FXML private TextField txtItemId, txtItemName, txtQuantity, txtStockType, txtThresholdLocation;
    @FXML private ComboBox<String> cmbSupplierName, cmbStorageLocation, cmbQualityStatus;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    void UpdateStockItem(ActionEvent event) {
        StockItem updatedItem = new StockItem(
                txtItemId.getText(), txtItemName.getText(), Integer.parseInt(txtQuantity.getText()),
                cmbSupplierName.getValue(), txtStockType.getText(), cmbStorageLocation.getValue(),
                Integer.parseInt(txtThresholdLocation.getText()), cmbQualityStatus.getValue()
        );
        officer.addStockItem(updatedItem); // Re-using add logic for update/save [cite: 9, 44]
    }

    @FXML void BackToMenu(ActionEvent event) { /* Navigation logic */ }
}