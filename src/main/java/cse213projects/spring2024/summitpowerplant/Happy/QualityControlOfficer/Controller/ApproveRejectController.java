package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.Product;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ApproveRejectController {
    @FXML private ComboBox<String> cmbProductId;
    @FXML private TextField txtQuality;
    @FXML private TextField txtProductName;

    @FXML
    public void initialize() {
        for (StockItem p : QualityControlOfficer.getInventory()) {
            cmbProductId.getItems().add(p.getItemId());
        }
    }

    @FXML
    public void Approve(ActionEvent actionEvent) {
        QualityControlOfficer.processDecision(cmbProductId.getValue(), txtProductName.getText(), txtQuality.getText(), true);
    }

    @FXML
    public void Reject(ActionEvent actionEvent) {
        QualityControlOfficer.processDecision(cmbProductId.getValue(), txtProductName.getText(), txtQuality.getText(), false);
    }

    @FXML
    public void Back(ActionEvent actionEvent) {
        // Scene switching logic
    }
}