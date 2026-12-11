
package dao;

import entity.Buyer;
import entity.Order;
import exception.BuyerNotFoundException;
import exception.EmptyOrderException;
import java.util.ArrayList;
import java.util.List;

public class BuyerService implements IBuyerService {
    private List<Buyer> buyers = new ArrayList<>();

    public Buyer getBuyerById(int buyerId) {
        for (Buyer buyer : buyers) {
            if (buyer.getBuyerID() == buyerId) return buyer;
        }
        throw new BuyerNotFoundException("Buyer not found");
    }

    public List<Buyer> getAllBuyers() {
        return new ArrayList<>(buyers);
    }

    public void addBuyer(Buyer buyerData) {
        if (buyerData == null) throw new BuyerNotFoundException("Invalid buyer");
        for (Buyer buyer : buyers) {
            if (buyer.getBuyerID() == buyerData.getBuyerID())
                throw new BuyerNotFoundException("Buyer already exists");
        }
        buyers.add(buyerData);
    }

    public void updateBuyer(Buyer buyerData) {
        if (buyerData == null) throw new BuyerNotFoundException("Invalid buyer");
        for (int i = 0; i < buyers.size(); i++) {
            if (buyers.get(i).getBuyerID() == buyerData.getBuyerID()) {
                buyers.set(i, buyerData);
                return;
            }
        }
        throw new BuyerNotFoundException("Buyer not found");
    }

    public void deleteBuyer(int buyerId) {
        buyers.remove(getBuyerById(buyerId));
    }

    public void placeOrder(Buyer buyer, Order order) {
        if (buyer == null || order == null)
            throw new BuyerNotFoundException("Invalid buyer or order");
        if (order.getItems() == null || order.getItems().isEmpty())
            throw new EmptyOrderException("Order must contain at least one item");
        buyer.placeOrder(order);
    }
}
