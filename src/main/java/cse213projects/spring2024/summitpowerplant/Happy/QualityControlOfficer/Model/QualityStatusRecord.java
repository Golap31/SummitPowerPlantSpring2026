package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;
import java.time.LocalDate;

public class QualityStatusRecord {
    public String itemId;
    public String itemName;
    public LocalDate inspectionDate;
    public String officerId;
    public String status;
    public String comments;
    public String defectDescription;

    public QualityStatusRecord(String itemId, String itemName, LocalDate inspectionDate, String officerId, String status, String comments, String defectDescription) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.inspectionDate = inspectionDate;
        this.officerId = officerId;
        this.status = status;
        this.comments = comments;
        this.defectDescription = defectDescription;
    }
}