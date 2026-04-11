package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class PowerreadingsController
{
    @javafx.fxml.FXML
    private TableColumn<Readings, Integer>  readingidTC;
    @javafx.fxml.FXML
    private TextField generatedpowerTF;
    @javafx.fxml.FXML
    private TextField unitIDTF;
    @javafx.fxml.FXML
    private TableColumn<Readings, Integer> unitidTC;
    @javafx.fxml.FXML
    private TableColumn<Readings, Double> generatedpowerTC;
    @javafx.fxml.FXML
    private TableView<Readings> PowerreadingsTV;
    @javafx.fxml.FXML
    private TextField readingidTF;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        readingidTC.setCellValueFactory(new PropertyValueFactory<>("readingid"));
        unitidTC.setCellValueFactory(new PropertyValueFactory<>("unitid"));
        generatedpowerTC.setCellValueFactory(new PropertyValueFactory<>("generatedpower"));

    }

    @javafx.fxml.FXML
    public void addOnClick(ActionEvent actionEvent) {
        if (readingidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a reading id");
            return;
        }
        if (unitIDTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a unit id");
            return;
        }
        int readingid = Integer.parseInt(readingidTF.getText().trim());
        int unitid = Integer.parseInt(unitIDTF.getText().trim());
        double generatedpower = Double.parseDouble(generatedpowerTF.getText());

        Readings readings = new Readings(readingid,unitid,generatedpower);

        File file = new File("readings.bin");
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

            oos.writeObject(readings);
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
        PowerreadingsTV.getItems().clear();

        try {
            File file = new File("readings.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Readings readings = (Readings) ois.readObject();
                    PowerreadingsTV.getItems().add(readings);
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