
package entity;

public class OrderItem {
    private int orderItemID;
    private Produce produce;
    private double quantityKg;

    public OrderItem() {
    }

    public OrderItem(int orderItemID, Produce produce, double quantityKg) {
        this.orderItemID = orderItemID;
        this.produce = produce;
        setQuantityKg(quantityKg);
    }

    public double subtotal() {
        return produce.getPricePerKg() * quantityKg;
    }

    public int getOrderItemID() { return orderItemID; }
    public void setOrderItemID(int orderItemID) {
        this.orderItemID = orderItemID;
    }

    public Produce getProduce() { return produce; }
    public void setProduce(Produce produce) { this.produce = produce; }

    public double getQuantityKg() { return quantityKg; }
    public void setQuantityKg(double quantityKg) {
        if (quantityKg <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (produce != null && quantityKg > produce.getQuantityKg()) {
            throw new IllegalArgumentException("Quantity exceeds available stock");
        }
        this.quantityKg = quantityKg;
    }
}
