
package entity;

import java.util.ArrayList;
import java.util.List;

public class Buyer {
    private int buyerID;
    private String businessName;
    private String contactEmail;
    private String city;
    private List<Order> orderHistory;

    public Buyer() {
        orderHistory = new ArrayList<>();
    }

    public Buyer(int buyerID, String businessName, String contactEmail, String city) {
        this.buyerID = buyerID;
        this.businessName = businessName;
        setContactEmail(contactEmail);
        this.city = city;
        this.orderHistory = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orderHistory.add(order);
    }

    public int getBuyerID() { return buyerID; }
    public void setBuyerID(int buyerID) { this.buyerID = buyerID; }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }

    public String getContactEmail() { return contactEmail; }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || contactEmail.indexOf('@') != contactEmail.lastIndexOf('@')
                || contactEmail.indexOf('@') == -1) {
            throw new IllegalArgumentException("Email must contain a single @");
        }
        this.contactEmail = contactEmail;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public List<Order> getOrderHistory() { return orderHistory; }
    public void setOrderHistory(List<Order> orderHistory) {
        this.orderHistory = orderHistory;
    }
}
