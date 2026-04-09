package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.InspectionRecord;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class QualityStatusController {
    @FXML private TableView<InspectionRecord> tableView;
    @FXML private TableColumn<InspectionRecord, String> collItemId, collItemName, collInspectionDate, collOfficerId, collStatus, collComments, collDefectDescription;

    @FXML
    public void initialize() {
        collItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        collItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        collInspectionDate.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        collOfficerId.setCellValueFactory(new PropertyValueFactory<>("officerId"));
        collStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        collComments.setCellValueFactory(new PropertyValueFactory<>("comments"));
        collDefectDescription.setCellValueFactory(new PropertyValueFactory<>("defectDescription"));

        tableView.setItems(FXCollections.observableArrayList(QualityControlOfficer.getInspectionHistory()));
    }
}