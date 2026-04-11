package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ConfirmsystemreadinesschecklistController
{
    @javafx.fxml.FXML
    private ComboBox<String> systemonlineCB;
    @javafx.fxml.FXML
    private ComboBox<String> checkedonCB;
    @javafx.fxml.FXML
    private TextField checklistidTF;
    @javafx.fxml.FXML
    private Label ouputlabel;
    @javafx.fxml.FXML
    private ComboBox<String> communicationactiveCB;
    @javafx.fxml.FXML
    private ComboBox<String> backupavailableCB;

    @javafx.fxml.FXML
    public void initialize() {
        systemonlineCB.getItems().addAll("Online", "Offline", "Maintenance", "Unknown");
        communicationactiveCB.getItems().addAll("Yes", "No", "Intermittent", "Unknown");
        backupavailableCB.getItems().addAll("Available", "Not Available", "In Progress", "Failed", "Unknown");
        checkedonCB.getItems().addAll("Checked", "Not Checked");
    }

    @javafx.fxml.FXML
    public void confirmOnAction(ActionEvent actionEvent) {
        if (checklistidTF.getText().trim().isEmpty()){
            ouputlabel.setText("Please enter a checklist id");
            return;
        }
        int checklistid = Integer.parseInt(checklistidTF.getText().trim());
        String systemonline = systemonlineCB.getValue();
        String communicationactive = communicationactiveCB.getValue();
        String checkedon = checkedonCB.getValue();
        String backupavailable = backupavailableCB.getValue();
        Checklist checklist = new Checklist(checklistid,systemonline, communicationactive,checkedon,backupavailable);

        File file = new File("checklist.bin");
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

            oos.writeObject(checklist);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }

        ouputlabel.setText("System readiness checklist has been confirmed");



    }

    @javafx.fxml.FXML
    public void backOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cse213projects/spring2024/summitpowerplant/ConsultingOfficer/consultingofficerdashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node)actionEvent.getSource()).getScene().getWindow();
        // set scene
        stage.setScene(scene);
        // show stage
        stage.show();
    }
}