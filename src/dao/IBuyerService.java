
package dao;

import entity.Buyer;
import entity.Order;
import java.util.List;

public interface IBuyerService {
    Buyer getBuyerById(int buyerId);
    List<Buyer> getAllBuyers();
    void addBuyer(Buyer buyerData);
    void updateBuyer(Buyer buyerData);
    void deleteBuyer(int buyerId);

    void placeOrder(Buyer buyer, Order order);
}
