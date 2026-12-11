
package dao;

import entity.OrderItem;
import java.util.List;

public interface IOrderItemService {
    OrderItem getOrderItemById(int orderItemId);
    List<OrderItem> getAllOrderItems();
    void addOrderItem(OrderItem orderItemData);
    void updateOrderItem(OrderItem orderItemData);
    void deleteOrderItem(int orderItemId);

    double subtotal(OrderItem orderItem);
}
