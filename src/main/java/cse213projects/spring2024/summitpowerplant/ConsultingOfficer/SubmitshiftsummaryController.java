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

public class SubmitshiftsummaryController
{
    @javafx.fxml.FXML
    private TableColumn<Shifts, LocalDate> submittedonTC;
    @javafx.fxml.FXML
    private TextField summaryIDTF;
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableView<Shifts> summaryTV;
    @javafx.fxml.FXML
    private TableColumn<Shifts, String> remarksTC;
    @javafx.fxml.FXML
    private TextField unitobservationsTF;
    @javafx.fxml.FXML
    private TextField issuesfacedTF;
    @javafx.fxml.FXML
    private DatePicker submittedOnDP;
    @javafx.fxml.FXML
    private TableColumn<Shifts, String> issuesfacedTC;
    @javafx.fxml.FXML
    private TableColumn<Shifts, String> summaryidTC;
    @javafx.fxml.FXML
    private TableColumn<Shifts, String> unitobservationsTC;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        summaryidTC.setCellValueFactory(new PropertyValueFactory<>("summaryid"));
        issuesfacedTC.setCellValueFactory(new PropertyValueFactory<>("issuesfaced"));
        unitobservationsTC.setCellValueFactory(new PropertyValueFactory<>("unitobservations"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("remarks"));
        submittedonTC.setCellValueFactory(new PropertyValueFactory<>("submittedon"));

    }

    @javafx.fxml.FXML
    public void addOnClick(ActionEvent actionEvent) {
        if (summaryIDTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a summary id");
            return;
        }
        if (issuesfacedTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a issue faced ");
            return;
        }
        if (remarksTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter remarks");
            return;
        }
        if (unitobservationsTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter unit observations");
            return;
        }
        int summaryid = Integer.parseInt(summaryIDTF.getText().trim());
        String  issuesfaced = issuesfacedTF.getText();
        String  unitobservations = unitobservationsTF.getText();
        String  remarks = remarksTF.getText();
        LocalDate submittedon  = submittedOnDP.getValue();
        Shifts shifts = new Shifts(summaryid,issuesfaced,unitobservations,remarks,submittedon);

        File file = new File("shifts.bin");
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

            oos.writeObject(shifts);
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
        summaryTV.getItems().clear();

        try {
            File file = new File("shifts.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Shifts shifts = (Shifts) ois.readObject();
                    summaryTV.getItems().add(shifts);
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