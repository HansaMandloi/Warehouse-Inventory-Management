package model;

public class AlertService implements StockObserver {
    @Override
    public void update(Product product, int currentQty) {
        System.out.println(" ALERT: Low stock for " + product.getName() + " — only " + currentQty + " left!");
    }
}
