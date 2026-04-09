package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.Product;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class VerifyStockController {
    @FXML private ComboBox<String> cmbProductId;
    @FXML private TextField txtProductQuality, txtProductQuantity, txtProductName, txtStroageLocation;

    @FXML
    public void initialize() {
        for (Product p : QualityControlOfficer.getInventory()) {
            cmbProductId.getItems().add(p.getProductId());
        }
    }

    @FXML
    public void Verify(ActionEvent actionEvent) {
        Product p = QualityControlOfficer.verifyProductInStock(cmbProductId.getValue());
        if (p != null) {
            txtProductName.setText(p.getProductName());
            txtProductQuality.setText(p.getQuality());
            txtProductQuantity.setText(String.valueOf(p.getQuantity()));
            txtStroageLocation.setText(p.getStorageLocation());
        }
    }

    @FXML
    public void Back(ActionEvent actionEvent) {
        // Scene switching logic
    }
}