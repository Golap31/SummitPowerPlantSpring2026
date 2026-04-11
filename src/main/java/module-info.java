module cse213projects.spring2024.summitpowerplant {
    requires javafx.controls;
    requires javafx.fxml;

    opens cse213projects.spring2024.summitpowerplant to javafx.fxml;
    opens cse213projects.spring2024.summitpowerplant.PlantManager to javafx.fxml,javafx.base;
    opens cse213projects.spring2024.summitpowerplant.ConsultingOfficer to javafx.fxml, javafx.base;

    exports cse213projects.spring2024.summitpowerplant;
}