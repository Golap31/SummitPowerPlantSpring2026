package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import javafx.event.*;
import javafx.scene.control.*;

public class ItemBySupplierController
{
    @javafx.fxml.FXML
    private TableColumn collStorageLocation;
    @javafx.fxml.FXML
    private TableColumn collThresholdLevel;
    @javafx.fxml.FXML
    private TableColumn collItemName;
    @javafx.fxml.FXML
    private TableColumn collStockType;
    @javafx.fxml.FXML
    private TableView tableItem;
    @javafx.fxml.FXML
    private TableColumn collItemId;
    @javafx.fxml.FXML
    private TableColumn collQualityStatus;
    @javafx.fxml.FXML
    private ComboBox cmbSupplierId;
    @javafx.fxml.FXML
    private TableColumn collQuantity;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void Load(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackToMenu(ActionEvent actionEvent) {
    }
}