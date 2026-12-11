
package dao;

import entity.DeliveryRoute;
import java.util.List;

public interface IDeliveryRouteService {
    DeliveryRoute getDeliveryRouteById(int deliveryRouteId);
    List<DeliveryRoute> getAllDeliveryRoutes();
    void addDeliveryRoute(DeliveryRoute deliveryRouteData);
    void updateDeliveryRoute(DeliveryRoute deliveryRouteData);
    void deleteDeliveryRoute(int deliveryRouteId);

    double estimateDeliveryWindow(DeliveryRoute route);
}
