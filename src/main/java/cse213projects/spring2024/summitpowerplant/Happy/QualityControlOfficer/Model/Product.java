package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;

public class Product {
    private String productId;
    private String productName;
    private String quality;
    private int quantity;
    private String storageLocation;

    public Product(String productId, String productName, String quality, int quantity, String storageLocation) {
        this.productId = productId;
        this.productName = productName;
        this.quality = quality;
        this.quantity = quantity;
        this.storageLocation = storageLocation;
    }

    // Getters and Setters
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }
    public int getQuantity() { return quantity; }
    public String getStorageLocation() { return storageLocation; }
}