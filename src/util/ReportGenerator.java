
package util;

import entity.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

public class ReportGenerator {

    // 1. Perishables nearing expiry
    public List<Produce> getPerishablesNearExpiry(List<Produce> produce, int daysThreshold) {
        List<Produce> result = new ArrayList<>();

        if (produce == null || produce.isEmpty()) {
            return result;
        }

        LocalDate today = LocalDate.now();

        for (Produce p : produce) {
            if (p instanceof Perishable && p.getBestBeforeDate() != null) {
                LocalDate expiry = p.getBestBeforeDate();

                if (!expiry.isBefore(today) &&
                        !expiry.isAfter(today.plusDays(daysThreshold))) {
                    result.add(p);
                }
            }
        }
        return result;
    }

    // 2. Top selling crops
    public Map<String, Double> getTopSellingCrops(List<OrderItem> items, int topN) {
        Map<String, Double> cropSales = new HashMap<>();

        if (items == null || items.isEmpty() || topN <= 0) {
            return cropSales;
        }

        for (OrderItem item : items) {
            String crop = item.getProduce().getCropName();

            cropSales.put(crop,
                    cropSales.getOrDefault(crop, 0.0) + item.getQuantityKg());
        }

        return getTopResults(cropSales, topN);
    }

    // 3. Most profitable farms
    public Map<String, Double> getMostProfitableFarms(List<Order> orders, int topN) {
        Map<String, Double> farmRevenue = new HashMap<>();

        if (orders == null || orders.isEmpty() || topN <= 0) {
            return farmRevenue;
        }

        for (Order order : orders) {
            for (OrderItem item : order.getItems()) {
                String farm = item.getProduce().getFarm().getFarmName();
                double revenue = item.subtotal();

                farmRevenue.put(farm,
                        farmRevenue.getOrDefault(farm, 0.0) + revenue);
            }
        }

        return getTopResults(farmRevenue, topN);
    }

    // 4. Low stock listings
    public List<Produce> getLowStockListings(List<Produce> produce, double thresholdKg) {
        List<Produce> result = new ArrayList<>();

        if (produce == null || produce.isEmpty()) {
            return result;
        }

        for (Produce p : produce) {
            if (p.getQuantityKg() < thresholdKg) {
                result.add(p);
            }
        }
        return result;
    }

    // 5. Monthly order volume by region
    public Map<String, Integer> getMonthlyOrderVolumeByRegion(
            List<Order> orders, Map<Integer, String> farmRegionLookup) {

        Map<String, Integer> result = new HashMap<>();

        if (orders == null || orders.isEmpty() ||
                farmRegionLookup == null || farmRegionLookup.isEmpty()) {
            return result;
        }

        for (Order order : orders) {
            YearMonth month = YearMonth.from(order.getOrderDate());

            for (OrderItem item : order.getItems()) {
                int farmId = item.getProduce().getFarm().getFarmID();
                String region = farmRegionLookup.get(farmId);

                if (region != null) {
                    String key = region + " - " + month;

                    result.put(key, result.getOrDefault(key, 0) + 1);
                }
            }
        }
        return result;
    }

    // 6. Frequent buyers
    public Map<String, Integer> getFrequentBuyers(List<Order> orders, int minOrders) {
        Map<String, Integer> buyerOrders = new HashMap<>();

        if (orders == null || orders.isEmpty()) {
            return buyerOrders;
        }

        for (Order order : orders) {
            String buyer = order.getBuyer().getBusinessName();

            buyerOrders.put(buyer,
                    buyerOrders.getOrDefault(buyer, 0) + 1);
        }

        buyerOrders.entrySet().removeIf(
                entry -> entry.getValue() <= minOrders);

        return buyerOrders;
    }

    // Helper method for top results
    private Map<String, Double> getTopResults(
            Map<String, Double> data, int topN) {

        Map<String, Double> result = new LinkedHashMap<>();

        data.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(topN)
                .forEach(entry -> result.put(entry.getKey(), entry.getValue()));

        return result;
    }
}
