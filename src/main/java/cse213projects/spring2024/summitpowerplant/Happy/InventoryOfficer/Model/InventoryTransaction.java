package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model;

public class InventoryTransaction {
    private String transactionID;
    private  String transactionDate;
    private String  itemID;
    private Integer changeQuantity;
    private  String  officerID;
    private String  actionType;

    public InventoryTransaction(String transactionID, String transactionDate, String itemID, Integer changeQuantity, String officerID, String actionType) {
        this.transactionID = transactionID;
        this.transactionDate = transactionDate;
        this.itemID = itemID;
        this.changeQuantity = changeQuantity;
        this.officerID = officerID;
        this.actionType = actionType;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public Integer getChangeQuantity() {
        return changeQuantity;
    }

    public void setChangeQuantity(Integer changeQuantity) {
        this.changeQuantity = changeQuantity;
    }

    public String getOfficerID() {
        return officerID;
    }

    public void setOfficerID(String officerID) {
        this.officerID = officerID;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    @Override
    public String toString() {
        return "InventoryTransaction{" +
                "transactionID='" + transactionID + '\'' +
                ", transactionDate='" + transactionDate + '\'' +
                ", itemID='" + itemID + '\'' +
                ", changeQuantity=" + changeQuantity +
                ", officerID='" + officerID + '\'' +
                ", actionType='" + actionType + '\'' +
                '}';
    }
}
