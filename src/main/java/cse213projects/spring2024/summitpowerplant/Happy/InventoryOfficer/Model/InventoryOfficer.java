package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model;

import java.util.ArrayList;

public class InventoryOfficer {
    private String warehouseZone;

    // Static lists so data is shared across all controllers
    private static ArrayList<StockItem> stockList = new ArrayList<>();
    private static ArrayList<Supplier> supplierList = new ArrayList<>();

    public InventoryOfficer() {}

    // Method to add a Stock Item
    public void addStockItem(StockItem newItem) {
        stockList.add(newItem);
    }

    // Method to remove a Stock Item by ID using a standard loop
    public boolean removeStockItem(String itemId) {
        for (int i = 0; i < stockList.size(); i++) {
            StockItem temp = stockList.get(i);
            if (temp.getItemId().equals(itemId)) {
                stockList.remove(i);
                return true;
                //break; // Exit loop once the item is found and removed
            }
        }
        return false;
    }

    // Method to add a New Supplier
    public void addNewSupplier(Supplier newSupplier) {
        supplierList.add(newSupplier);
    }

    // Method to remove a Supplier by ID using a standard loop
    public boolean removeSupplier(String supplierId) {
        for (int i = 0; i < supplierList.size(); i++) {
            Supplier temp = supplierList.get(i);
            if (temp.getSupplierId().equals(supplierId)) {
                supplierList.remove(i);
                return true;
                 // Exit loop once the supplier is found and removed
            }
        }
        return false;
    }

    // Method to search items (Returns a new list of matches)
    public ArrayList<StockItem> searchStockItem(String query) {
        ArrayList<StockItem> results = new ArrayList<>();
        for (int i = 0; i < stockList.size(); i++) {
            StockItem item = stockList.get(i);
            // Simple check if name or ID contains the query string
            if (item.getItemName().contains(query) || item.getItemId().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    // Method to get all stock for the TableView
    public ArrayList<StockItem> viewInventoryHistory() {
        return stockList;
    }

    // Method to filter stock by supplier name
    public ArrayList<StockItem> stockBySupplier(String supplierName) {
        ArrayList<StockItem> filtered = new ArrayList<>();
        for (int i = 0; i < stockList.size(); i++) {
            StockItem item = stockList.get(i);
            if (item.getSupplierName().equals(supplierName)) {
                filtered.add(item);
            }
        }
        return filtered;
    }
}