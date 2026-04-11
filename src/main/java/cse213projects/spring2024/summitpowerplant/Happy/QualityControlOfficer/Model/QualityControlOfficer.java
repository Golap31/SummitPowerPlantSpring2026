package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;

import cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model.StockItem;

import java.util.ArrayList;
import java.time.LocalDate;


public class QualityControlOfficer {
    private static String officerId = "QCO-77";
    private static String name = "Officer Happy";

    private static ArrayList<StockItem> inventory = new ArrayList<>();
    private static ArrayList<InspectionRecord> inspectionHistory = new ArrayList<>();
    private static ArrayList<Notification> sentNotifications = new ArrayList<>();

    static {
//        inventory.add(new StockItem("P001", "Turbine Shell",5, "Pending" , "Sector 7G"));
//        inventory.add(new StockItem("P002", "Coolant Valve",12, "Pending", "Sector 3B"));
    }

    public static void processDecision(String productId, String productName, String quality, boolean isApproved) {
        String status = isApproved ? "Approved" : "Rejected";
        String comment = isApproved ? "Passed safety standards." : "Failed quality threshold.";

        InspectionRecord record = new InspectionRecord(
                productId, productName, officerId, LocalDate.now(), status, comment, "None"
        );
        inspectionHistory.add(record);
    }

    public static void updateProductQuality(String productId, String newQuality) {
        for (StockItem p : inventory) {
            if (p.getItemId().equals(productId)) {
                p.setQualityStatus(newQuality);
                break;
            }
        }
    }


    public static void reportProductDefect(String productId, String productName, String defectDesc) {
        InspectionRecord defectRecord = new InspectionRecord(
                productId, productName, officerId, LocalDate.now(), "Defective", "Urgent Attention Required", defectDesc
        );
        inspectionHistory.add(defectRecord);
    }


    public static void sendNotification(String receiverId, String itemId, String subject, String msg, LocalDate date) {
        Notification note = new Notification(receiverId, itemId, subject, msg, date);
        sentNotifications.add(note);
    }


    public static StockItem verifyProductInStock(String itemId) {
        for (StockItem p : inventory) {
            if (p.getItemId().equals(itemId)) {
                return p;
            }
        }
        return null;
    }


    public static ArrayList<StockItem> getInventory() {
        return inventory;
    }

    public static ArrayList<InspectionRecord> getInspectionHistory() {
        return inspectionHistory;
    }

    public static String getOfficerId() {
        return officerId;
    }

    public static String getName() {
        return name;
    }
}