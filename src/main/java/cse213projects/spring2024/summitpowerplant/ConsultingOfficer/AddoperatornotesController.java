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

public class AddoperatornotesController
{
    @javafx.fxml.FXML
    private TextField createdbyTF;
    @javafx.fxml.FXML
    private TextField notetextTF;
    @javafx.fxml.FXML
    private TableView<Notes> noteTV;
    @javafx.fxml.FXML
    private TableColumn<Notes, Integer>  noteIDTC;
    @javafx.fxml.FXML
    private TextField noteidTF;
    @javafx.fxml.FXML
    private DatePicker createdonDP;
    @javafx.fxml.FXML
    private TableColumn<Notes,String> notetextTC;
    @javafx.fxml.FXML
    private TableColumn<Notes, String> createdbyTC;
    @javafx.fxml.FXML
    private TableColumn <Notes, LocalDate>createdonTC;
    @javafx.fxml.FXML
    private Label outputlabel;

    @javafx.fxml.FXML
    public void initialize() {
        noteIDTC.setCellValueFactory(new PropertyValueFactory<>("noteid"));
        notetextTC.setCellValueFactory(new PropertyValueFactory<>("notetext"));
        createdbyTC.setCellValueFactory(new PropertyValueFactory<>("createdby"));
        createdonTC.setCellValueFactory(new PropertyValueFactory<>("createdon"));


    }

    @javafx.fxml.FXML
    public void addOnClick(ActionEvent actionEvent) {
        if (noteidTF.getText().trim().isEmpty()){
            outputlabel.setText("Please enter a note id");
            return;
        }
        int noteid = Integer.parseInt(noteidTF.getText().trim());
        String notetext = notetextTF.getText();
        String createdby = createdbyTF.getText();
        LocalDate createdon = createdonDP.getValue();
        Notes notes = new Notes(noteid,notetext,createdby,createdon);

        File file = new File("notes.bin");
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

            oos.writeObject(notes);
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
        noteTV.getItems().clear();

        try {
            File file = new File("notes.bin");

            if (!file.exists()) {
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            try {

                while (true) {
                    Notes notes = (Notes) ois.readObject();
                    noteTV.getItems().add(notes);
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