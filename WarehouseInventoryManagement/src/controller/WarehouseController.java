package controller;

import model.*;
import view.WarehouseView;

import java.util.*;

public class WarehouseController {
    private List<Warehouse> warehouses = new ArrayList<>();
    private WarehouseView view = new WarehouseView();
    private AlertService alertService = new AlertService();

    public void start() {
        System.out.println(" Welcome to Warehouse Inventory Tracker");
        // Create two warehouses
        warehouses.add(new Warehouse("Pune Warehouse"));
        warehouses.add(new Warehouse("Indore Warehouse"));

        for (Warehouse w : warehouses) {
            w.addObserver(alertService);
        }

        while (true) {
            int choice = view.showMenu();
            switch (choice) {
                case 1 -> addProductToWarehouse();
                case 2 -> receiveShipment();
                case 3 -> fulfillOrder();
                case 4 -> displayAllWarehouses();
                case 5 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println(" Invalid choice");
            }
        }
    }

    private Warehouse selectWarehouse() {
        System.out.println("\nSelect Warehouse:");
        for (int i = 0; i < warehouses.size(); i++) {
            System.out.println((i + 1) + ". " + warehouses.get(i).getName());
        }
        int choice = view.getIntInput("Enter choice: ");
        return warehouses.get(choice - 1);
    }

    private void addProductToWarehouse() {
        Warehouse warehouse = selectWarehouse();

        int id = view.getIntInput("Enter Product ID: ");
        String name = view.getStringInput("Enter Product Name: ");
        String category = view.getStringInput("Enter Category: ");
        String brand = view.getStringInput("Enter Brand: ");
        double price = view.getDoubleInput("Enter Price: ");
        int qty = view.getIntInput("Enter Initial Quantity: ");
        int threshold = view.getIntInput("Enter Reorder Threshold: ");

        Product p = new Product(id, name, category, brand, price);
        warehouse.addProduct(p, qty, threshold);
    }

    private void receiveShipment() {
        Warehouse warehouse = selectWarehouse();
        int id = view.getIntInput("Enter Product ID to Receive: ");
        int qty = view.getIntInput("Enter Quantity: ");

        for (Product p : warehouse.getStock().keySet()) {
            if (p.getId() == id) {
                warehouse.receiveShipment(p, qty);
                return;
            }
        }
        System.out.println("Product not found!");
    }

    private void fulfillOrder() {
        Warehouse warehouse = selectWarehouse();
        int id = view.getIntInput("Enter Product ID to Fulfill: ");
        int qty = view.getIntInput("Enter Quantity: ");

        for (Product p : warehouse.getStock().keySet()) {
            if (p.getId() == id) {
                warehouse.fulfillOrder(p, qty);
                return;
            }
        }
        System.out.println(" Product not found!");
    }

    private void displayAllWarehouses() {
        for (Warehouse w : warehouses) {
            w.displayStock();
        }
    }
}
