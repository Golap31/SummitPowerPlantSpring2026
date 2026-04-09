package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;

import java.util.ArrayList;
import java.time.LocalDate;

/**
 * User Model: QualityControlOfficer
 * All data and methods are static for easy access across all controllers.
 */
public class QualityControlOfficer {
    // Static user info (representing the logged-in officer)
    private static String officerId = "QCO-77";
    private static String name = "Officer Happy";

    // Static ArrayLists to store data globally during runtime
    private static ArrayList<Product> inventory = new ArrayList<>();
    private static ArrayList<InspectionRecord> inspectionHistory = new ArrayList<>();
    private static ArrayList<Notification> sentNotifications = new ArrayList<>();

    // Static block to initialize dummy data
    static {
        inventory.add(new Product("P001", "Turbine Shell", "Pending", 5, "Sector 7G"));
        inventory.add(new Product("P002", "Coolant Valve", "Pending", 12, "Sector 3B"));
    }

    // --- Static Business Logic Methods ---

    /**
     * Logic for ApproveRejectController
     */
    public static void processDecision(String productId, String productName, String quality, boolean isApproved) {
        String status = isApproved ? "Approved" : "Rejected";
        String comment = isApproved ? "Passed safety standards." : "Failed quality threshold.";

        InspectionRecord record = new InspectionRecord(
                productId, productName, officerId, LocalDate.now(), status, comment, "None"
        );
        inspectionHistory.add(record);
    }

    /**
     * Logic for InspectQualityController
     */
    public static void updateProductQuality(String productId, String newQuality) {
        for (Product p : inventory) {
            if (p.getProductId().equals(productId)) {
                p.setQuality(newQuality);
                break;
            }
        }
    }

    /**
     * Logic for ReportDefectController
     */
    public static void reportProductDefect(String productId, String productName, String defectDesc) {
        InspectionRecord defectRecord = new InspectionRecord(
                productId, productName, officerId, LocalDate.now(), "Defective", "Urgent Attention Required", defectDesc
        );
        inspectionHistory.add(defectRecord);
    }

    /**
     * Logic for SendNotificationController
     */
    public static void sendNotification(String receiverId, String itemId, String subject, String msg, LocalDate date) {
        Notification note = new Notification(receiverId, itemId, subject, msg, date);
        sentNotifications.add(note);
    }

    /**
     * Logic for VerifyStockController
     */
    public static Product verifyProductInStock(String productId) {
        for (Product p : inventory) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        return null;
    }

    // --- Static Getters ---

    public static ArrayList<Product> getInventory() {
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