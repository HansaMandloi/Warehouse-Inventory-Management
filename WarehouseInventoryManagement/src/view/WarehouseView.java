package view;

import java.util.Scanner;

public class WarehouseView {
    private Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n==== Warehouse Inventory Menu ====");
        System.out.println("1. Add Product");
        System.out.println("2. Receive Shipment");
        System.out.println("3. Fulfill Order");
        System.out.println("4. Display Stock");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
        return sc.nextInt();
    }

    public int getIntInput(String message) {
        System.out.print(message);
        return sc.nextInt();
    }

    public String getStringInput(String message) {
        System.out.print(message);
        return sc.next();
    }

    public double getDoubleInput(String message) {
        System.out.print(message);
        return sc.nextDouble();
    }
}
