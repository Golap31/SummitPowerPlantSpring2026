package cse213projects.spring2024.summitpowerplant.Rose.ConsultingOfficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class consultingofficerdashboardController
{

    @javafx.fxml.FXML
    private BorderPane PlantManagerDashboardBP;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void logoutOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cse213projects/spring2024/summitpowerplant/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        // set scene
        stage.setScene(scene);
        // show stage
        stage.show();
    }

    @Deprecated
    public void confirmsystemreadinesschecklistOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void DashboardOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void updateunitstatusesOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void viewinstructionsOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void viewallunitstausesOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void addoperatornotesOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void enterpowergenerationreadingsOnClick(ActionEvent actionEvent) {
    }

    @Deprecated
    public void submitshiftsummaryOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ManageLeaveRequestsOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewreportsofemployeesOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void sendinstructionsOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void assigntasksOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewunitstatusOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewpowergenerationsummaryOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewfaultyreports(ActionEvent actionEvent) {
    }
}