package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class QualityControlDashboardController {

    private void openNewWindow(String fxmlPath, String title) {
        URL fxmlLocation = getClass().getResource(fxmlPath);

        if (fxmlLocation == null) {
            System.err.println("CRITICAL ERROR: Could not find FXML file at: " + fxmlPath);
            return;
        }

        try {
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
    void openApproveReject(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/ApproveRejectView.fxml", "Approve or Reject Products");
    }

    @FXML
    void openInspectQuality(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/InspectQualityView.fxml", "Quality Inspection");
    }

    @FXML
    void openInspectionHistory(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/QualityInspectionHistoryView.fxml", "Inspection Records");
    }

    @FXML
    void openQualityStatus(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/QualityStatusView.fxml", "Current Quality Status");
    }

    @FXML
    void openReportDefect(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/ReportDefectView.fxml", "Report Product Defect");
    }

    @FXML
    void openSendNotification(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/SendNotificationView.fxml", "Send Notification");
    }

    @FXML
    void openVerifyStock(ActionEvent event) {
        openNewWindow("/cse213projects/spring2024/summitpowerplant/Happy/QualityControlOfficer/VerifyStockView.fxml", "Verify Inventory Stock");
    }
}