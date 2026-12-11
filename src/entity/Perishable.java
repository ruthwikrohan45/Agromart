
package entity;

import java.time.LocalDate;

public class Perishable extends Produce {
    private int shelfLifeDays;

    public Perishable() {
    }

    public Perishable(int produceID, String cropName, double quantityKg,
                      double pricePerKg, LocalDate bestBeforeDate,
                      int shelfLifeDays) {
        super(produceID, cropName, quantityKg, pricePerKg, bestBeforeDate);
        this.shelfLifeDays = shelfLifeDays;
    }

    public void applyDiscountIfNearExpiry() {
        if (isNearExpiry(shelfLifeDays)) {
            System.out.println("Perishable produce is near expiry.");
        }
    }

    public int getShelfLifeDays() { return shelfLifeDays; }
    public void setShelfLifeDays(int shelfLifeDays) {
        this.shelfLifeDays = shelfLifeDays;
    }
}
