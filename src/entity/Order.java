
package entity;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Order {
    private int orderID;
    private Buyer buyer;
    private List<OrderItem> items;
    private String status;
    private LocalDate orderDate;

    public Order() {
        items = new ArrayList<>();
        status = "Placed";
        orderDate = LocalDate.now();
    }

    public Order(int orderID, Buyer buyer, List<OrderItem> items, String status) {
        this.orderID = orderID;
        this.buyer = buyer;
        this.items = items;
        this.status = status;
        this.orderDate = LocalDate.now();
    }

    public Order(int orderID, Buyer buyer, List<OrderItem> items,
                 String status, LocalDate orderDate) {
        this.orderID = orderID;
        this.buyer = buyer;
        this.items = items;
        this.status = status;
        this.orderDate = orderDate;
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.subtotal();
        }
        return total;
    }

    public synchronized void confirm() {
        if (items == null || items.isEmpty()) {
            throw new IllegalStateException("Order must contain at least one item");
        }

        for (OrderItem item : items) {
            if (item.getQuantityKg() > item.getProduce().getQuantityKg()) {
                throw new IllegalArgumentException("Insufficient produce stock");
            }
        }

        List<OrderItem> reservedItems = new ArrayList<>();

        try {
            for (OrderItem item : items) {
                item.getProduce().reduceStock(item.getQuantityKg());
                reservedItems.add(item);
            }
            status = "Confirmed";
        } catch (RuntimeException e) {
            for (OrderItem item : reservedItems) {
                Produce produce = item.getProduce();
                produce.setQuantityKg(
                        produce.getQuantityKg() + item.getQuantityKg()
                );
            }
            throw e;
        }
    }

    public int getOrderID() { return orderID; }
    public void setOrderID(int orderID) { this.orderID = orderID; }

    public Buyer getBuyer() { return buyer; }
    public void setBuyer(Buyer buyer) { this.buyer = buyer; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }
}
