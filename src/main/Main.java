
package main;

import entity.*;
import java.time.LocalDate;
import dao.*;
import util.ConcurrencyManager;

public class Main {
    public static void main(String[] args) {

        // Create Farm
        Farm farm = new Farm();
        farm.setFarmID(1);
        farm.setFarmName("Green Farm");
        farm.setRegion("Tamil Nadu");

        // Create Buyer
        Buyer buyer = new Buyer();
        buyer.setBuyerID(101);
        buyer.setBusinessName("Fresh Stores");
        buyer.setContactEmail("fresh@gmail.com");

        // Polymorphism
        Produce p1 = new Perishable();
        p1.setProduceID(1);
        p1.setCropName("Tomato");
        p1.setQuantityKg(50);
        p1.setPricePerKg(30);
        p1.setBestBeforeDate(LocalDate.now().plusDays(3));

        Produce p2 = new NonPerishable();
        p2.setProduceID(2);
        p2.setCropName("Rice");
        p2.setQuantityKg(100);
        p2.setPricePerKg(50);

        // Add produce to farm
        farm.listProduce(p1);
        farm.listProduce(p2);

        // Create Order
        Order order = new Order();
        order.setOrderID(501);
        order.setBuyer(buyer);

        OrderItem item1 = new OrderItem(1, p1, 5);
        OrderItem item2 = new OrderItem(2, p2, 10);

        order.getItems().add(item1);
        order.getItems().add(item2);

        buyer.placeOrder(order);

        // Calculate total
        System.out.println("Order Total: " + order.calculateTotal());

        // Confirm order and reserve stock
        order.confirm();
        System.out.println("Order Status: " + order.getStatus());

        // Display remaining stock
        System.out.println("Tomato Stock: " + p1.getQuantityKg());
        System.out.println("Rice Stock: " + p2.getQuantityKg());

        // Show validation error
        try {
            p1.setQuantityKg(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        try {
            buyer.setContactEmail("invalidemail");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        ConcurrencyManager manager = new ConcurrencyManager(
                new FarmService(),
                new ProduceService(),
                new OrderService(),
                new DeliveryRouteService()
        );

        System.out.println("Near Expiry: " +
                manager.bulkNearExpirySweep(7).size());

        System.out.println("Delivery Routes: " +
                manager.recalculateDeliveryETAs().size());

        System.out.println("Dashboard: " +
                manager.loadDashboard(7));

        manager.fulfillOrdersParallel(new java.util.ArrayList<>());

    }
}
