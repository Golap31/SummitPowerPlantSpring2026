package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.InventoryOfficer;
import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.Supplier;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AddNewSupplierController {
    @FXML private TextField txtSupplierId, txtSupplierName, txtAddress, txtContactName;
    @FXML private ComboBox<String> cmbCategory;

    private InventoryOfficer officer = new InventoryOfficer();

    @FXML
    public void initialize() {
        cmbCategory.getItems().addAll("Electrical", "Mechanical", "Fuel");
    }

    @FXML
    void AddSupplier(ActionEvent event) {
        Supplier s = new Supplier(
                txtSupplierId.getText(), txtSupplierName.getText(),
                txtContactName.getText(), txtAddress.getText(), cmbCategory.getValue()
        );
        officer.addNewSupplier(s); //
    }

    @FXML void BackToMenu(ActionEvent event) { /* Scene Switch Logic */ }
}