package cse213projects.spring2024.summitpowerplant.PlantManager;

import cse213projects.spring2024.summitpowerplant.AppendableObjectOutputStream;
import cse213projects.spring2024.summitpowerplant.ConsultingOfficer.Checklist;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class LeaveRequestsController
{
    @javafx.fxml.FXML
    private TextField employeenameTF;
    @javafx.fxml.FXML
    private ComboBox<String> leavetypeCB;
    @javafx.fxml.FXML
    private ComboBox<String> statusCB;
    @javafx.fxml.FXML
    private TextField requestidTF;
    @javafx.fxml.FXML
    private TextField employeeidTF;
    @javafx.fxml.FXML
    private Label outputLabel;

    @javafx.fxml.FXML
    public void initialize() {
        leavetypeCB.getItems().addAll("Emergency Leave", "Sick Leave", "Maternity Leave","Paternity Leave" );
        statusCB.getItems().addAll( "Approved", "Disapproved");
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
        if (employeeidTF.getText().trim().isEmpty()){
            outputLabel.setText("Please enter an employee id");
            return;
        }
        if (requestidTF.getText().trim().isEmpty()){
            outputLabel.setText("Please enter a request  id");
            return;
        }
        int employeeid = Integer.parseInt(employeeidTF.getText().trim());
        int requestid = Integer.parseInt(requestidTF.getText().trim());
        String employeename = employeenameTF.getText();
        String leavetype = leavetypeCB.getValue();
        String status = statusCB.getValue();

        Requests requests = new Requests(employeeid,requestid,employeename,leavetype,status);

        File file = new File("request.bin");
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

            oos.writeObject(requests);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }

        outputLabel.setText("The leave request has been " + status.toString());

    }
}