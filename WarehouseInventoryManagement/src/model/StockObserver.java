package model;

public interface StockObserver {
    void update(Product product, int currentQty);
}
