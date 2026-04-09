package cse213projects.spring2024.summitpowerplant.Happy;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainMenuController {

    @FXML
    void goToInventoryDashboard(ActionEvent event) throws IOException {
        Parent dashboardRoot = FXMLLoader.load(getClass().getResource("/cse213projects/spring2024/summitpowerplant/Happy/InventoryOfficer/InventoryDashboard.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(dashboardRoot));
        stage.setTitle("Inventory Officer Dashboard");
        stage.show();
    }

    @FXML
    void goToQualityControlDashboard(ActionEvent event) throws IOException {
        // Path to the QC Dashboard we created earlier
        Parent qcRoot = FXMLLoader.load(getClass().getResource("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/QualityControlDashboard.fxml"));

        // Get current stage
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Switch scene
        stage.setScene(new Scene(qcRoot));
        stage.setTitle("Quality Control Officer Dashboard");
        stage.show();
    }
}