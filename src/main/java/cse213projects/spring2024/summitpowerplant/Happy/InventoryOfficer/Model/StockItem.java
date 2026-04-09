package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model;

public class StockItem {
    private String itemId;
    private String itemName;
    private Integer quantity;
    private String stockType;
    private String supplierName;
    private String storageLocation;
    private Integer  thresholdLevel;
    private String qualityStatus;

    public StockItem(String itemID, String itemName, Integer quantity, String stockType, String supplierName, String storageLocation, Integer thresholdLevel, String qualityStatus) {
        this.itemId = itemID;
        this.itemName = itemName;
        this.quantity = quantity;
        this.stockType = stockType;
        this.supplierName = supplierName;
        this.storageLocation = storageLocation;
        this.thresholdLevel = thresholdLevel;
        this.qualityStatus = qualityStatus;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getStockType() {
        return stockType;
    }

    public void setStockType(String stockType) {
        this.stockType = stockType;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public Integer getThresholdLevel() {
        return thresholdLevel;
    }

    public void setThresholdLevel(Integer thresholdLevel) {
        this.thresholdLevel = thresholdLevel;
    }

    public String getQualityStatus() {
        return qualityStatus;
    }

    public void setQualityStatus(String qualityStatus) {
        this.qualityStatus = qualityStatus;
    }

    @Override
    public String toString() {
        return "StockItem{" +
                "itemID='" + itemId + '\'' +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                ", stockType='" + stockType + '\'' +
                ", supplierName='" + supplierName + '\'' +
                ", storageLocation='" + storageLocation + '\'' +
                ", thresholdLevel=" + thresholdLevel +
                ", qualityStatus='" + qualityStatus + '\'' +
                '}';
    }
}
