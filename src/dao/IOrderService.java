
package dao;

import entity.Order;
import java.util.List;

public interface IOrderService {
    Order getOrderById(int orderId);
    List<Order> getAllOrders();
    void addOrder(Order orderData);
    void updateOrder(Order orderData);
    void deleteOrder(int orderId);

    double calculateTotal(Order order);
    void confirm(Order order);
}
