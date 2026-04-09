package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class InventoryDashboardController {

    private void openNewWindow(String fxmlPath, String title) {
        // Step 1: Get the resource URL
        URL fxmlLocation = getClass().getResource(fxmlPath);

        // Step 2: Check if the file was actually found
        if (fxmlLocation == null) {
            System.err.println("CRITICAL ERROR: Could not find FXML file at: " + fxmlPath);
            System.err.println("Please check: src/main/resources" + fxmlPath);
            return;
        }

        try {
            // Step 3: Load the FXML using the URL directly
            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.err.println("FAILED TO LOAD: " + title);
            e.printStackTrace();
        }
    }

    @FXML
    void openAddStock(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/AddStockView.fxml", "Add New Stock");
    }

    @FXML
    void openRemoveStock(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/RemoveStockView.fxml", "Remove Stock");
    }

    @FXML
    void openInventoryHistory(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/InventoryHistoryView.fxml", "Inventory History");
    }

    @FXML
    void openAddNewSupplier(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/AddNewSupplierView.fxml", "Register New Supplier");
    }

    @FXML
    void openRemoveSupplier(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/RemoveSupplierView.fxml", "Remove Supplier");
    }

    @FXML
    void openSearchStock(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/SearchItemView.fxml", "Search Inventory");
    }

    @FXML
    void openStockBySupplier(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/ItemBySupplierView.fxml", "Stock by Supplier Report");
    }

    @FXML
    void openUpdateStock(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/UpdateStockView.fxml", "Update Existing Stock");
    }
}