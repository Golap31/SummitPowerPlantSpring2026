package cse213projects.spring2024.summitpowerplant.Rose.PlantManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LeaveRequestsController
{
    @javafx.fxml.FXML
    private TableColumn employeenameTC;
    @javafx.fxml.FXML
    private TableColumn leavetypeTC;
    @javafx.fxml.FXML
    private TextField employeenameTF;
    @javafx.fxml.FXML
    private ComboBox leavetypeCB;
    @javafx.fxml.FXML
    private TableView leaverequestsTV;
    @javafx.fxml.FXML
    private TableColumn statusTC;
    @javafx.fxml.FXML
    private ComboBox statusCB;
    @javafx.fxml.FXML
    private TextField requestidTF;
    @javafx.fxml.FXML
    private TableColumn employeeTC;
    @javafx.fxml.FXML
    private TextField employeeidTF;
    @javafx.fxml.FXML
    private TableColumn requestidTC;
    @javafx.fxml.FXML
    private Label outputLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void LoadOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cse213projects/spring2024/summitpowerplant/PlantManager/plantmanagerdashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        // set scene
        stage.setScene(scene);
        // show stage
        stage.show();
    }

    @javafx.fxml.FXML
    public void submitOnClick(ActionEvent actionEvent) {
    }
}