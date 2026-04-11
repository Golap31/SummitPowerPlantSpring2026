package cse213projects.spring2024.summitpowerplant.Happy.InventoryOfficer.Model;

import java.util.ArrayList;

public class InventoryOfficer {
    private String warehouseZone;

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
            }
        }
        return false;
    }

    public void addNewSupplier(Supplier newSupplier) {
        supplierList.add(newSupplier);
    }

    public boolean removeSupplier(String supplierId) {
        for (int i = 0; i < supplierList.size(); i++) {
            Supplier temp = supplierList.get(i);
            if (temp.getSupplierId().equals(supplierId)) {
                supplierList.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<StockItem> searchStockItem(String query) {
        ArrayList<StockItem> results = new ArrayList<>();
        for (int i = 0; i < stockList.size(); i++) {
            StockItem item = stockList.get(i);
            if (item.getItemName().contains(query) || item.getItemId().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    public ArrayList<StockItem> viewInventoryHistory() {
        return stockList;
    }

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