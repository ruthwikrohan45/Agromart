
package entity;

import java.time.LocalDate;

public abstract class Produce {
    private int produceID;
    private String cropName;
    private double quantityKg;
    private double pricePerKg;
    private LocalDate bestBeforeDate;
    private Farm farm;
    public Produce() {
    }

    public Produce(int produceID, String cropName, double quantityKg,
                   double pricePerKg, LocalDate bestBeforeDate) {
        this.produceID = produceID;
        this.cropName = cropName;
        setQuantityKg(quantityKg);
        setPricePerKg(pricePerKg);
        this.bestBeforeDate = bestBeforeDate;
    }

    public boolean isNearExpiry(int days) {
        LocalDate today = LocalDate.now();
        return !bestBeforeDate.isBefore(today)
                && !bestBeforeDate.isAfter(today.plusDays(days));
    }

    public synchronized void reduceStock(double kg) {
        if (kg <= 0 || kg > quantityKg) {
            throw new IllegalArgumentException("Insufficient produce stock");
        }
        quantityKg -= kg;
    }

    public int getProduceID() { return produceID; }
    public void setProduceID(int produceID) { this.produceID = produceID; }

    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }

    public double getQuantityKg() { return quantityKg; }
    public void setQuantityKg(double quantityKg) {
        if (quantityKg < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantityKg = quantityKg;
    }

    public double getPricePerKg() { return pricePerKg; }
    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.pricePerKg = pricePerKg;
    }

    public LocalDate getBestBeforeDate() { return bestBeforeDate; }
    public void setBestBeforeDate(LocalDate bestBeforeDate) {
        this.bestBeforeDate = bestBeforeDate;
    }
    public Farm getFarm() {
        return farm;
    }

    public void setFarm(Farm farm) {
        this.farm = farm;
    }
}
