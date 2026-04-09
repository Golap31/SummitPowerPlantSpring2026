package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AddStockController {
    @FXML private TextField txtItemId, txtItemName, txtQuantity, txtStockType, txtThresholdLocation;
    @FXML private ComboBox<String> cmbSupplierName, cmbStorageLocation, cmbQualityStatus;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    public void initialize() {
        cmbSupplierName.getItems().addAll("Global Parts", "Power Source Inc");
        cmbStorageLocation.getItems().addAll("Warehouse A", "Warehouse B");
        cmbQualityStatus.getItems().addAll("Pending", "Approved", "Defective");
    }

    @FXML
    void AddStockItem(ActionEvent event) {
        String itemId = txtItemId.getText();
        String textName = txtItemName.getText();
        int quantity = Integer.parseInt(txtQuantity.getText());
        String supplierName = cmbSupplierName.getValue();
        String stockType = txtStockType.getText();
        String storageLocation = cmbStorageLocation.getValue();
        int thresholdLevel = Integer.parseInt(txtThresholdLocation.getText());
        String qualitySatus = cmbQualityStatus.getValue();



        StockItem item = new StockItem(
                itemId,
                textName,
                quantity,
                supplierName,
                stockType,
                storageLocation,
                thresholdLevel,
                qualitySatus

        );
        officer.addStockItem(item);
    }

    @FXML void BackToMenu(ActionEvent event) { /* Scene Switch Logic */ }
}