package supermarket;

import java.math.BigDecimal;

/** A household appliance, which pays a fixed surcharge for its size. */
public class Appliance extends Product {

    private static final BigDecimal HANDLING_SURCHARGE = new BigDecimal("2.00");

    public Appliance(String name, int units, BigDecimal unitPrice, BigDecimal unitWeightKg) {
        super(name, units, unitPrice, unitWeightKg);
    }

    @Override
    protected BigDecimal getSurcharge() {
        return HANDLING_SURCHARGE;
    }
}
