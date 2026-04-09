package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
public class ItemBySupplierController {
    @FXML
    private ComboBox<String> cmbSupplierId;
    @FXML private TableView<StockItem> tableItem;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    void Load(ActionEvent event) {
        // Filters items by the selected supplier [cite: 16]
        tableItem.getItems().setAll(officer.stockBySupplier(cmbSupplierId.getValue()));
    }
    @FXML void BackToMenu(ActionEvent event) { /* Logic */ }
}