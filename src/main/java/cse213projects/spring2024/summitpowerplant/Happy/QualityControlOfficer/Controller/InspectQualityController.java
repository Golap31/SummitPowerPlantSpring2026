package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.Product;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class InspectQualityController {
    @FXML private ComboBox<String> cmbQuality;
    @FXML private ComboBox<String> cmbProductId;

    @FXML
    public void initialize() {
        cmbQuality.getItems().addAll("Excellent", "Good", "Average", "Poor", "Damaged");
        for (StockItem p : QualityControlOfficer.getInventory()) {
            cmbProductId.getItems().add(p.getItemId());
        }
    }

    @FXML
    public void Save(ActionEvent actionEvent) {
        QualityControlOfficer.updateProductQuality(cmbProductId.getValue(), cmbQuality.getValue());
    }

    @FXML
    public void BackToMenu(ActionEvent actionEvent) {
        // Scene switching logic
    }
}