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

public class AssignTasksController
{
    @javafx.fxml.FXML
    private TableColumn<Tasks, LocalDate> assigneddateTC;
    @javafx.fxml.FXML
    private DatePicker assigneddateDP;
    @javafx.fxml.FXML
    private TableColumn<Tasks,Integer> assignmentidTC;
    @javafx.fxml.FXML
    private TableView<Tasks> TasksTV;
    @javafx.fxml.FXML
    private TextField assignmentidTF;
    @javafx.fxml.FXML
    private TableColumn<Tasks, String> employeenameTC;
    @javafx.fxml.FXML
    private TextField employeenameTF;
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableColumn<Tasks, String> remarksTC;
    @javafx.fxml.FXML
    private TextField taskTitleTF;
    @javafx.fxml.FXML
    private TableColumn<Tasks,String> taskTitleTC;
    @javafx.fxml.FXML
    private TableColumn<Tasks, Integer> employeeidTC;
    @javafx.fxml.FXML
    private TextField employeeidTF;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        assignmentidTC.setCellValueFactory(new PropertyValueFactory<>("assignmentid"));
        employeeidTC.setCellValueFactory(new PropertyValueFactory<>("employeeid"));
        employeenameTC.setCellValueFactory(new PropertyValueFactory<>("employeename"));
        taskTitleTC.setCellValueFactory(new PropertyValueFactory<>("tasktitle"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("remarks"));
        assigneddateTC.setCellValueFactory(new PropertyValueFactory<>("assigned"));

    }

    @javafx.fxml.FXML
    public void ViewOnClick(ActionEvent actionEvent) {
        TasksTV.getItems().clear();

        try {
            File file = new File("task.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Tasks tasks = (Tasks) ois.readObject();
                    TasksTV.getItems().add(tasks);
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
    public void addassignmentdetailsOnClick(ActionEvent actionEvent) {
        if (assignmentidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter an assignment  id");
            return;
        }
        if (employeeidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter an employee id");
            return;
        }
        if (employeenameTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter an employee name");
            return;
        }
        if (taskTitleTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a task title");
            return;
        }
        if (remarksTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a remark");
            return;
        }

        int assignmentid = Integer.parseInt(assignmentidTF.getText().trim());
        int employeeid = Integer.parseInt(employeeidTF.getText().trim());
        String  employeename = employeenameTF.getText();
        String tasktitle = taskTitleTF.getText();
        String remarks = remarksTF.getText();
        LocalDate assigned = assigneddateDP.getValue();
        Tasks tasks = new Tasks(assignmentid,employeeid,employeename,tasktitle,remarks,assigned);

        File file = new File("task.bin");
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

            oos.writeObject(tasks);
            oos.close();

        } catch (Exception ex) {
            System.out.println("There was a error while reading from bin file!");
        }
        outputlabel.setText("Task has been assigned ");

    }
}