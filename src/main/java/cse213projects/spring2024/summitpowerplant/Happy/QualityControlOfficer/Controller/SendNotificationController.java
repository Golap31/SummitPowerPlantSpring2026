package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SendNotificationController {
    @FXML private TextArea txtMSG;
    @FXML private TextField txtSubject;
    @FXML private ComboBox<String> cmbReciverId, cmbItemId;
    @FXML private DatePicker dateNotification;

    @FXML
    public void initialize() {
        cmbReciverId.getItems().addAll("Manager-01", "Maintenance-Head", "Safety-Dept");
        cmbItemId.getItems().addAll("P001", "P002", "P003");
    }

    @FXML
    public void Send(ActionEvent actionEvent) {
        QualityControlOfficer.sendNotification(
                cmbReciverId.getValue(), cmbItemId.getValue(),
                txtSubject.getText(), txtMSG.getText(), dateNotification.getValue()
        );
    }

    @FXML
    public void Back(ActionEvent actionEvent) {
        // Scene switching logic
    }
}