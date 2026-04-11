package cse213projects.spring2024.summitpowerplant.PlantManager;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import cse213projects.spring2024.summitpowerplant.ConsultingOfficer.Notes;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class FaultyreportsController
{
    @javafx.fxml.FXML
    private DatePicker reportdateDP;
    @javafx.fxml.FXML
    private TableView<Reports> reportsTV;
    @javafx.fxml.FXML
    private TextField reportidTF;
    @javafx.fxml.FXML
    private TextField unitidTF;
    @javafx.fxml.FXML
    private TableColumn<Reports,String> severityTC;
    @javafx.fxml.FXML
    private TableColumn<Reports, Integer> reportidTC;
    @javafx.fxml.FXML
    private TableColumn<Reports, Integer> unitidTC;
    @javafx.fxml.FXML
    private TextField descriptionTF;
    @javafx.fxml.FXML
    private TableColumn <Reports, LocalDate> reportdateTC;
    @javafx.fxml.FXML
    private TableColumn<Reports, String> descriptionTC;
    @javafx.fxml.FXML
    private ComboBox<String> severityCB;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        reportidTC.setCellValueFactory(new PropertyValueFactory<>("reportid"));
        unitidTC.setCellValueFactory(new PropertyValueFactory<>("unitid"));
        severityTC.setCellValueFactory(new PropertyValueFactory<>("severity"));
        reportdateTC.setCellValueFactory(new PropertyValueFactory<>("description"));
        descriptionTC.setCellValueFactory(new PropertyValueFactory<>("reportdate"));
        severityCB.getItems().addAll("Low","Medium","High","Critical");


    }

    @javafx.fxml.FXML
    public void saveOnClick(ActionEvent actionEvent) {
        if (reportidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a report id");
            return;
        }
        if (unitidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a unit id");
            return;
        }
        int reportid = Integer.parseInt(reportidTF.getText().trim());
        int unitid = Integer.parseInt(unitidTF.getText().trim());
        String severity = severityCB.getValue();
        String description = descriptionTF.getText();
        LocalDate reportdate = reportdateDP.getValue();
        Reports reports = new Reports(reportid,unitid,severity,description,reportdate);

        File file = new File("report.bin");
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

            oos.writeObject(reports);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }
        outputlabel.setText("The faulty report has been added successfully. ");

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
    public void viewOnClick(ActionEvent actionEvent) {
        reportsTV.getItems().clear();

        try {
            File file = new File("report.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Reports reports = (Reports) ois.readObject();
                    reportsTV.getItems().add(reports);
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