
package dao;

import entity.Order;
import exception.EmptyOrderException;
import exception.StockReservationConflictException;
import java.util.ArrayList;
import java.util.List;

public class OrderService implements IOrderService {
    private List<Order> orders = new ArrayList<>();

    public Order getOrderById(int orderId) {
        for (Order order : orders) {
            if (order.getOrderID() == orderId) return order;
        }
        return null;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public void addOrder(Order orderData) {
        if (orderData == null || orderData.getItems() == null ||
                orderData.getItems().isEmpty())
            throw new EmptyOrderException("Order must contain items");

        if (getOrderById(orderData.getOrderID()) != null)
            throw new EmptyOrderException("Order already exists");

        orders.add(orderData);
    }

    public void updateOrder(Order orderData) {
        if (orderData == null || getOrderById(orderData.getOrderID()) == null)
            throw new EmptyOrderException("Order not found");

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderID() == orderData.getOrderID()) {
                orders.set(i, orderData);
                return;
            }
        }
    }

    public void deleteOrder(int orderId) {
        Order order = getOrderById(orderId);
        if (order == null) throw new EmptyOrderException("Order not found");
        orders.remove(order);
    }

    public double calculateTotal(Order order) {
        if (order == null || order.getItems() == null || order.getItems().isEmpty())
            throw new EmptyOrderException("Order must contain items");
        return order.calculateTotal();
    }

    public void confirm(Order order) {
        if (order == null || order.getItems() == null || order.getItems().isEmpty())
            throw new EmptyOrderException("Order must contain items");

        try {
            order.confirm();
        } catch (RuntimeException e) {
            throw new StockReservationConflictException(
                    "Order stock reservation failed: " + e.getMessage()
            );
        }
    }
}
