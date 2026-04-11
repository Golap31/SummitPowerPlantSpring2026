package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class ViewallunitsController
{
    @javafx.fxml.FXML
    private TableView<Units> unitTV;
    @javafx.fxml.FXML
    private TextField unitnameTF;
    @javafx.fxml.FXML
    private TextField unitidTF;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;
    @javafx.fxml.FXML
    private TableColumn<Units, String> statusTC;
    @javafx.fxml.FXML
    private TableColumn<Units, Integer> unitidTC;
    @javafx.fxml.FXML
    private DatePicker lastupdatedDP;
    @javafx.fxml.FXML
    private TableColumn<Units, String> unitnameTC;
    @javafx.fxml.FXML
    private TableColumn <Units, LocalDate> lastupdatedTC;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        statusCB.getItems().addAll("Normal", "Warning", "Critical");
        unitidTC.setCellValueFactory(new PropertyValueFactory<>("unitid"));
        unitnameTC.setCellValueFactory(new PropertyValueFactory<>("unitname"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        lastupdatedTC.setCellValueFactory(new PropertyValueFactory<>("lastupdated"));

    }

    @javafx.fxml.FXML
    public void addOnClick(ActionEvent actionEvent) {
        if (unitidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a unit id");
            return;
        }
        if (unitnameTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a unit name");
            return;
        }
        int unitid = Integer.parseInt(unitidTF.getText().trim());
        String unitname = unitnameTF.getText();
        String status = statusCB.getValue();
        LocalDate lastupdated = lastupdatedDP.getValue();
        Units units = new Units(unitid,unitname,status,lastupdated);

        File file = new File("units.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;

        try {
            if (file.exists()) {
                // Header exist
                fos = new FileOutputStream(file, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                // Header does not exist
                fos = new FileOutputStream(file);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(units);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }

    }

    @javafx.fxml.FXML
    public void backOnClick(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cse213projects/spring2024/summitpowerplant/ConsultingOfficer/consultingofficerdashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        // set scene
        stage.setScene(scene);
        // show stage
        stage.show();
    }

    @javafx.fxml.FXML
    public void viewOnClick(ActionEvent actionEvent) {
        unitTV.getItems().clear();

        try {
            File file = new File("units.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Units units = (Units)ois.readObject();
                    unitTV.getItems().add(units);
                }

            } catch (EOFException efo) {
                ois.close();
                System.out.println("End of file reached!");
            }

        } catch (Exception e) {
            System.out.println("There was a problem reading from bin file!");
        }
    }
}