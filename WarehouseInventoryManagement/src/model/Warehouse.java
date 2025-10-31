package model;

import java.util.*;

public class Warehouse {
    private String name;
    private Map<Product, Integer> stockLevels = new HashMap<>();
    private Map<Product, Integer> reorderThresholds = new HashMap<>();
    private List<StockObserver> observers = new ArrayList<>();

    public Warehouse(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // ✅ ADD PRODUCT
    public void addProduct(Product product, int quantity, int threshold) {
        stockLevels.put(product, quantity);
        reorderThresholds.put(product, threshold);
        System.out.println(" Product " + product.getName() + " added to " + name);
    }

    // ✅ RECEIVE SHIPMENT (Increase Stock)
    public void receiveShipment(Product product, int quantity) {
        if (!stockLevels.containsKey(product)) {
            System.out.println(" Product not found in warehouse!");
            return;
        }
        stockLevels.put(product, stockLevels.get(product) + quantity);
        System.out.println(" Shipment received for " + product.getName() + ": +" + quantity);
    }

    // ✅ FULFILL ORDER (Decrease Stock)
    public void fulfillOrder(Product product, int quantity) {
        if (!stockLevels.containsKey(product)) {
            System.out.println(" Product not found in warehouse!");
            return;
        }

        int currentQty = stockLevels.get(product);
        if (quantity > currentQty) {
            System.out.println("Not enough stock for " + product.getName());
            return;
        }

        stockLevels.put(product, currentQty - quantity);
        System.out.println("Order fulfilled for " + product.getName() + ": -" + quantity);

        // Check for low stock
        if (stockLevels.get(product) < reorderThresholds.get(product)) {
            notifyObservers(product, stockLevels.get(product));
        }
    }

    // ✅ DISPLAY STOCK
    public void displayStock() {
        System.out.println("\n🏬 Warehouse: " + name);
        for (Map.Entry<Product, Integer> entry : stockLevels.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            int threshold = reorderThresholds.get(p);
            System.out.println("→ " + p.getName() + " | Qty: " + qty + " | Threshold: " + threshold);
        }
    }

    // ✅ OBSERVER FUNCTIONS
    public void addObserver(StockObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Product product, int quantity) {
        for (StockObserver o : observers) {
            o.update(product, quantity);
        }
    }

    // ✅ FIX — this is the method your controller needs
    public Map<Product, Integer> getStock() {
        return stockLevels;
    }
}
