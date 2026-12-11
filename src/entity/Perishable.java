package entity;

import java.time.LocalDate;

public class Perishable extends Produce {
    private int shelfLifeDays;
    private boolean discountApplied = false;

    public Perishable() {
    }

    public Perishable(int produceID, String cropName, double quantityKg,
                      double pricePerKg, LocalDate bestBeforeDate,
                      int shelfLifeDays) {
        super(produceID, cropName, quantityKg, pricePerKg, bestBeforeDate);
        this.shelfLifeDays = shelfLifeDays;
    }

    public void applyDiscountIfNearExpiry() {
        if (isNearExpiry(shelfLifeDays) && !discountApplied) {
            double discountedPrice = getPricePerKg() * 0.90;
            setPricePerKg(discountedPrice);
            discountApplied = true;

            System.out.println("10% discount applied to near-expiry produce.");
            System.out.println("New Price per Kg: " + getPricePerKg());
        }
    }

    public int getShelfLifeDays() {
        return shelfLifeDays;
    }

    public void setShelfLifeDays(int shelfLifeDays) {
        this.shelfLifeDays = shelfLifeDays;
    }
}
