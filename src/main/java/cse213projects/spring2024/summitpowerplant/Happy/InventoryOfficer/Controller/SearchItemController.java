package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SearchItemController {
    @FXML
    private TextField txtFilterItem;
    @FXML private TableView<StockItem> tableItem;
    @FXML private TableColumn<StockItem, String> collItemId, collItemName, collQuantity, collStockType, collSupplierName, collStorageLocation, collThresholdLevel, collQualityStatus;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    void Search(ActionEvent event) {
        // Use the officer's search method [cite: 14]
        tableItem.getItems().setAll(officer.searchStockItem(txtFilterItem.getText()));
    }
}