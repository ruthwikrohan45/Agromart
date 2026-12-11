
package entity;

public class DeliveryRoute {
    private int routeID;
    private Farm farm;
    private Buyer buyer;
    private double distanceKm;
    private double estimatedHours;

    public DeliveryRoute() {
    }

    public DeliveryRoute(int routeID, Farm farm, Buyer buyer,
                         double distanceKm, double estimatedHours) {
        this.routeID = routeID;
        this.farm = farm;
        this.buyer = buyer;
        this.distanceKm = distanceKm;
        this.estimatedHours = estimatedHours;
    }

    public double estimateDeliveryWindow() {
        return estimatedHours;
    }

    public int getRouteID() { return routeID; }
    public void setRouteID(int routeID) { this.routeID = routeID; }

    public Farm getFarm() { return farm; }
    public void setFarm(Farm farm) { this.farm = farm; }

    public Buyer getBuyer() { return buyer; }
    public void setBuyer(Buyer buyer) { this.buyer = buyer; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public double getEstimatedHours() { return estimatedHours; }
    public void setEstimatedHours(double estimatedHours) {
        this.estimatedHours = estimatedHours;
    }
}
