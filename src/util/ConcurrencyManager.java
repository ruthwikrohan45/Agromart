
package util;

import dao.*;
import entity.*;
import exception.StockReservationConflictException;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ConcurrencyManager {

    private IFarmService farmService;
    private IProduceService produceService;
    private IOrderService orderService;
    private IDeliveryRouteService routeService;

    public ConcurrencyManager(
            IFarmService farmService,
            IProduceService produceService,
            IOrderService orderService,
            IDeliveryRouteService routeService) {

        this.farmService = farmService;
        this.produceService = produceService;
        this.orderService = orderService;
        this.routeService = routeService;
    }

    // 1. Parallel order fulfillment
    public void fulfillOrdersParallel(List<Order> orders) {

        System.out.println("Order processing started: " + LocalDateTime.now());

        List<CompletableFuture<Void>> tasks = new ArrayList<>();

        for (Order order : orders) {
            CompletableFuture<Void> task =
                    CompletableFuture.runAsync(() -> orderService.confirm(order));

            tasks.add(task);
        }

        try {
            CompletableFuture.allOf(
                    tasks.toArray(new CompletableFuture[0])
            ).join();

            System.out.println("All orders processed successfully");

        } catch (RuntimeException e) {
            throw new StockReservationConflictException(
                    "Order fulfillment failed: " + e.getMessage()
            );
        }

        System.out.println("Order processing completed: " + LocalDateTime.now());
    }

    // 2. Bulk near-expiry scanning
    public List<Produce> bulkNearExpirySweep(int days) {

        List<CompletableFuture<List<Produce>>> tasks = new ArrayList<>();

        for (Farm farm : farmService.getAllFarms()) {

            CompletableFuture<List<Produce>> task =
                    CompletableFuture.supplyAsync(() ->
                            farm.getListedProduce().stream()
                                    .filter(p -> produceService.isNearExpiry(p, days))
                                    .collect(Collectors.toList())
                    );

            tasks.add(task);
        }

        List<Produce> result = new ArrayList<>();

        for (CompletableFuture<List<Produce>> task : tasks) {
            result.addAll(task.join());
        }

        return result;
    }

    // 3. Concurrent delivery ETA calculation
    public Map<DeliveryRoute, Double> recalculateDeliveryETAs() {

        List<DeliveryRoute> routes = routeService.getAllDeliveryRoutes();

        Map<DeliveryRoute, CompletableFuture<Double>> tasks =
                new LinkedHashMap<>();

        for (DeliveryRoute route : routes) {

            CompletableFuture<Double> task =
                    CompletableFuture.supplyAsync(() ->
                            routeService.estimateDeliveryWindow(route)
                    );

            tasks.put(route, task);
        }

        Map<DeliveryRoute, Double> result = new LinkedHashMap<>();

        for (Map.Entry<DeliveryRoute, CompletableFuture<Double>> entry
                : tasks.entrySet()) {

            result.put(entry.getKey(), entry.getValue().join());
        }

        return result;
    }

    // 4. Concurrent dashboard loading
    public Map<String, Object> loadDashboard(int days) {

        CompletableFuture<Integer> activeListings =
                CompletableFuture.supplyAsync(() ->
                        produceService.getAllProduces().size()
                );

        CompletableFuture<Integer> nearExpiryAlerts =
                CompletableFuture.supplyAsync(() ->
                        bulkNearExpirySweep(days).size()
                );

        CompletableFuture<Long> incomingOrders =
                CompletableFuture.supplyAsync(() ->
                        orderService.getAllOrders().stream()
                                .filter(o -> "Placed".equalsIgnoreCase(o.getStatus()))
                                .count()
                );

        CompletableFuture<Double> totalRevenue =
                CompletableFuture.supplyAsync(() ->
                        orderService.getAllOrders().stream()
                                .filter(o -> "Confirmed".equalsIgnoreCase(o.getStatus()))
                                .mapToDouble(Order::calculateTotal)
                                .sum()
                );

        CompletableFuture.allOf(
                activeListings,
                nearExpiryAlerts,
                incomingOrders,
                totalRevenue
        ).join();

        Map<String, Object> dashboard = new LinkedHashMap<>();

        dashboard.put("Active Listings", activeListings.join());
        dashboard.put("Near Expiry Alerts", nearExpiryAlerts.join());
        dashboard.put("Incoming Orders", incomingOrders.join());
        dashboard.put("Total Revenue", totalRevenue.join());

        return dashboard;
    }
}
