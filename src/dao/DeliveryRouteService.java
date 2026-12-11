
package dao;

import entity.DeliveryRoute;
import exception.DeliveryRouteNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class DeliveryRouteService implements IDeliveryRouteService {
    private List<DeliveryRoute> routes = new ArrayList<>();

    public DeliveryRoute getDeliveryRouteById(int deliveryRouteId) {
        for (DeliveryRoute route : routes) {
            if (route.getRouteID() == deliveryRouteId) return route;
        }
        throw new DeliveryRouteNotFoundException("Delivery route not found");
    }

    public List<DeliveryRoute> getAllDeliveryRoutes() {
        return new ArrayList<>(routes);
    }

    public void addDeliveryRoute(DeliveryRoute deliveryRouteData) {
        if (deliveryRouteData == null)
            throw new DeliveryRouteNotFoundException("Invalid delivery route");

        for (DeliveryRoute route : routes) {
            if (route.getRouteID() == deliveryRouteData.getRouteID())
                throw new DeliveryRouteNotFoundException("Route already exists");
        }

        routes.add(deliveryRouteData);
    }

    public void updateDeliveryRoute(DeliveryRoute deliveryRouteData) {
        if (deliveryRouteData == null)
            throw new DeliveryRouteNotFoundException("Invalid delivery route");

        for (int i = 0; i < routes.size(); i++) {
            if (routes.get(i).getRouteID() == deliveryRouteData.getRouteID()) {
                routes.set(i, deliveryRouteData);
                return;
            }
        }
        throw new DeliveryRouteNotFoundException("Delivery route not found");
    }

    public void deleteDeliveryRoute(int deliveryRouteId) {
        routes.remove(getDeliveryRouteById(deliveryRouteId));
    }

    public double estimateDeliveryWindow(DeliveryRoute route) {
        if (route == null)
            throw new DeliveryRouteNotFoundException("Route is required");
        return route.estimateDeliveryWindow();
    }
}
