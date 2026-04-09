package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;
import java.time.LocalDate;

public class InspectionRecord {
    private String itemId;
    private String itemName;
    private String officerId;
    private LocalDate inspectionDate;
    private String status;
    private String comments;
    private String defectDescription;

    public InspectionRecord(String itemId, String itemName, String officerId, LocalDate inspectionDate, String status, String comments, String defectDescription) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.officerId = officerId;
        this.inspectionDate = inspectionDate;
        this.status = status;
        this.comments = comments;
        this.defectDescription = defectDescription;
    }

    // Getters
    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getOfficerId() { return officerId; }
    public LocalDate getInspectionDate() { return inspectionDate; }
    public String getStatus() { return status; }
    public String getComments() { return comments; }
    public String getDefectDescription() { return defectDescription; }
}