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

public class ViewcurrentunitstatusController
{
    @javafx.fxml.FXML
    private TableColumn unitIDTC;
    @javafx.fxml.FXML
    private TableView unitstatusTV;
    @javafx.fxml.FXML
    private TableColumn statusTC;
    @javafx.fxml.FXML
    private TextField unitIDTF;
    @javafx.fxml.FXML
    private DatePicker lastupdatedDP;
    @javafx.fxml.FXML
    private TableColumn unitnameTC;
    @javafx.fxml.FXML
    private TextField unitNameTF;
    @javafx.fxml.FXML
    private TextField statusTF;
    @javafx.fxml.FXML
    private TableColumn lastupdatedTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loadOnClick(ActionEvent actionEvent) {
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