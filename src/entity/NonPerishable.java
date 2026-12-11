
package entity;

import java.time.LocalDate;

public class NonPerishable extends Produce {

    public NonPerishable() {
    }

    public NonPerishable(int produceID, String cropName, double quantityKg,
                         double pricePerKg, LocalDate bestBeforeDate) {
        super(produceID, cropName, quantityKg, pricePerKg, bestBeforeDate);
    }
}
