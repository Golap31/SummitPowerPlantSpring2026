package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.Product;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ReportDefectcontroller {
    @FXML private ComboBox<String> cmbProductId;
    @FXML private TextField txtDefect, txtProductName;

    @FXML
    public void initialize() {
        for (StockItem p : QualityControlOfficer.getInventory()) {
            cmbProductId.getItems().add(p.getItemId());
        }
    }

    @FXML
    public void ReportDefect(ActionEvent actionEvent) {
        QualityControlOfficer.reportProductDefect(cmbProductId.getValue(), txtProductName.getText(), txtDefect.getText());
    }

    @FXML
    public void Back(ActionEvent actionEvent) {
        // Scene switching logic
    }
}