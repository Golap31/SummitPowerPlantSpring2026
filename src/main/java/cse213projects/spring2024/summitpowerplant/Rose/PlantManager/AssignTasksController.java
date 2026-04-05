package cse213projects.spring2024.summitpowerplant.Rose.PlantManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AssignTasksController
{
    @javafx.fxml.FXML
    private TableColumn assigneddateTC;
    @javafx.fxml.FXML
    private DatePicker assigneddateDP;
    @javafx.fxml.FXML
    private TableColumn assignmentidTC;
    @javafx.fxml.FXML
    private TableView TasksTV;
    @javafx.fxml.FXML
    private TextField assignmentidTF;
    @javafx.fxml.FXML
    private TableColumn employeenameTC;
    @javafx.fxml.FXML
    private TextField employeenameTF;
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableColumn remarksTC;
    @javafx.fxml.FXML
    private TextField taskTitleTF;
    @javafx.fxml.FXML
    private TableColumn taskTitleTC;
    @javafx.fxml.FXML
    private TableColumn employeeidTC;
    @javafx.fxml.FXML
    private TextField employeeidTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ViewOnClick(ActionEvent actionEvent) {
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
    public void addassignmentdetailsOnClick(ActionEvent actionEvent) {

    }
}