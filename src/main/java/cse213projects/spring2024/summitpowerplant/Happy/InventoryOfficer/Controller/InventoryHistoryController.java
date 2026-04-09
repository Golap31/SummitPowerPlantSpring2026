package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class InventoryHistoryController {
    @FXML private TableColumn<StockItem, String> collStorageLocation;
    @FXML private TableColumn<StockItem, Integer> collThresholdLevel;
    @FXML private TableColumn<StockItem, String> collItemName;
    @FXML private TableColumn<StockItem, String> collStockType;
    @FXML private TableView<StockItem> tableItem;
    @FXML private TableColumn<StockItem, String> collSupplierName;
    @FXML private TableColumn<StockItem, String> collItemId;
    @FXML private TableColumn<StockItem, String> collQualityStatus;
    @FXML private TableColumn<StockItem, Integer> collQuantity;

    // Instance of the User Model containing the logic
    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    public void initialize() {
        // 1. Link columns to StockItem variables using PropertyValueFactory
        collItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        collItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        collQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        collStockType.setCellValueFactory(new PropertyValueFactory<>("stockType"));
        collSupplierName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        collStorageLocation.setCellValueFactory(new PropertyValueFactory<>("storageLocation"));
        collThresholdLevel.setCellValueFactory(new PropertyValueFactory<>("thresholdLevel"));
        collQualityStatus.setCellValueFactory(new PropertyValueFactory<>("qualityStatus"));

        // 2. Use the User Model method to populate the table
        tableItem.getItems().addAll(officer.viewInventoryHistory());
    }

    @FXML
    public void BackToMenu(ActionEvent actionEvent) {
        // Code to switch back to the main dashboard scene
    }
}