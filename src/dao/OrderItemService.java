
package dao;

import entity.OrderItem;
import java.util.ArrayList;
import java.util.List;
import exception.InvalidListingException;
import exception.InsufficientProduceException;

public class OrderItemService implements IOrderItemService {
    private List<OrderItem> orderItems = new ArrayList<>();

    public OrderItem getOrderItemById(int orderItemId) {
        for (OrderItem item : orderItems) {
            if (item.getOrderItemID() == orderItemId) return item;
        }
        throw new InvalidListingException("Order item not found");
    }

    public List<OrderItem> getAllOrderItems() {
        return new ArrayList<>(orderItems);
    }

    public void addOrderItem(OrderItem orderItemData) {
        if (orderItemData == null || orderItemData.getProduce() == null)
            throw new InvalidListingException("Invalid order item");

        if (orderItemData.getQuantityKg() <= 0)
            throw new InsufficientProduceException("Quantity must be greater than zero");

        if (orderItemData.getQuantityKg() >
                orderItemData.getProduce().getQuantityKg())
            throw new InsufficientProduceException("Insufficient stock");

        for (OrderItem item : orderItems) {
            if (item.getOrderItemID() == orderItemData.getOrderItemID())
                throw new InvalidListingException("Order item already exists");
        }

        orderItems.add(orderItemData);
    }

    public void updateOrderItem(OrderItem orderItemData) {
        if (orderItemData == null)
            throw new InvalidListingException("Invalid order item");

        for (int i = 0; i < orderItems.size(); i++) {
            if (orderItems.get(i).getOrderItemID() == orderItemData.getOrderItemID()) {
                orderItems.set(i, orderItemData);
                return;
            }
        }
        throw new InvalidListingException("Order item not found");
    }

    public void deleteOrderItem(int orderItemId) {
        orderItems.remove(getOrderItemById(orderItemId));
    }

    public double subtotal(OrderItem orderItem) {
        if (orderItem == null)
            throw new InvalidListingException("Order item is required");
        return orderItem.subtotal();
    }
}
