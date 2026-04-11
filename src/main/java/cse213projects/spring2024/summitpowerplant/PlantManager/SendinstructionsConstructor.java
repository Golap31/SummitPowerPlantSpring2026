package cse213projects.spring2024.summitpowerplant.PlantManager;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import cse213projects.spring2024.summitpowerplant.ConsultingOfficer.Checklist;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SendinstructionsConstructor
{
    @javafx.fxml.FXML
    private TextField messageTF;
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TextField receiveridTF;
    @javafx.fxml.FXML
    private Label outputlabel;
    @javafx.fxml.FXML
    private TextField instructionidTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void SendOnClick(ActionEvent actionEvent) {
        if (instructionidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter an instructions id");
            return;
        }
        if (receiveridTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a receiver id");
            return;
        }
        if (messageTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a message");
            return;
        }
        if (nameTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a name");
            return;
        }
        int instructionid = Integer.parseInt(instructionidTF.getText().trim());
        int receiverid = Integer.parseInt(receiveridTF.getText().trim());
        String message = messageTF.getText();
        String name = nameTF.getText();
        Instructions instructions = new Instructions(instructionid,receiverid,message,name);

        File file = new File("instructions.bin");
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

            oos.writeObject(instructions);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }

        outputlabel.setText("The instruction has been sent . ");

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
}