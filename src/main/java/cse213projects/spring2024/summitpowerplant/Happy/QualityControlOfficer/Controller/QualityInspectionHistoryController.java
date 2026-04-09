package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Controller;

import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.InspectionRecord;
import cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model.QualityControlOfficer;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class QualityInspectionHistoryController {
    @FXML private TableView<InspectionRecord> tableItem;
    @FXML private TableColumn<InspectionRecord, String> collItemId, collItemName, collofficerId, collQualityStatus, collInspectionDate;

    @FXML
    public void initialize() {
        collItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        collItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        collofficerId.setCellValueFactory(new PropertyValueFactory<>("officerId"));
        collInspectionDate.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        collQualityStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        tableItem.setItems(FXCollections.observableArrayList(QualityControlOfficer.getInspectionHistory()));
    }
}