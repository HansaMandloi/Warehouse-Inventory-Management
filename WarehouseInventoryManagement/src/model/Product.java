package model;

public class Product {
    private int id;
    private String name;
    private String category;
    private String brand;
    private double price;

    public Product(int id, String name, String category, String brand, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Product ID: " + id + ", Name: " + name + ", Category: " + category +
               ", Brand: " + brand + ", Price: ₹" + price;
    }
}
