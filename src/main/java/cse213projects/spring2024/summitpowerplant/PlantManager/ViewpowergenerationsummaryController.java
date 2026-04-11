package cse213projects.spring2024.summitpowerplant.PlantManager;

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

public class ViewpowergenerationsummaryController
{
    @javafx.fxml.FXML
    private TableColumn<Summary, Integer>  summaryIDTC;
    @javafx.fxml.FXML
    private TextField summaryIDTF;
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableColumn<Summary, String>  remarksTC;
    @javafx.fxml.FXML
    private DatePicker reportdataDP;
    @javafx.fxml.FXML
    private TableView<Summary> SummaryTV;
    @javafx.fxml.FXML
    private TextField totalgenerationTF;
    @javafx.fxml.FXML
    private TableColumn<Summary, Double>  totalgenerationTC;
    @javafx.fxml.FXML
    private TableColumn<Summary, LocalDate>  reportdateTC;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        summaryIDTC.setCellValueFactory(new PropertyValueFactory<>("summaryid"));
        totalgenerationTC.setCellValueFactory(new PropertyValueFactory<>("totalgeneration"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("remarks"));
        reportdateTC.setCellValueFactory(new PropertyValueFactory<>("reportdate"));
    }

    @javafx.fxml.FXML
    public void LoadOnClick(ActionEvent actionEvent) {
        SummaryTV.getItems().clear();

        try {
            File file = new File("summary.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Summary summary = (Summary) ois.readObject();
                    SummaryTV.getItems().add(summary);
                }

            } catch (EOFException efo) {
                ois.close();
                System.out.println("End of file reached!");
            }

        } catch (Exception e) {
            System.out.println("There was a problem reading from bin file!");
        }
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
    public void addOnClick(ActionEvent actionEvent) {
        if (summaryIDTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a summary id");
            return;
        }
        if (remarksTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a remark ");
            return;
        }


        int summaryid = Integer.parseInt(summaryIDTF.getText().trim());
        double totalgeneration= Double.parseDouble(totalgenerationTF.getText().trim());
        String  remarks = remarksTF.getText();
        LocalDate reportdate = reportdataDP.getValue();
        Summary summary = new Summary(summaryid,totalgeneration,remarks,reportdate);

        File file = new File("summary.bin");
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

            oos.writeObject(summary);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }
        outputlabel.setText("Reading saved successfully");

    }
}