package supermarket;

import java.math.BigDecimal;

/** A drink. Only alcoholic ones pay a surcharge. */
public class Drink extends Product {

    private static final BigDecimal ALCOHOL_SURCHARGE = new BigDecimal("0.50");

    private final boolean alcoholic;

    public Drink(String name, int units, BigDecimal unitPrice, BigDecimal unitWeightKg,
                 boolean alcoholic) {
        super(name, units, unitPrice, unitWeightKg);
        this.alcoholic = alcoholic;
    }

    @Override
    protected BigDecimal getSurcharge() {
        return alcoholic ? ALCOHOL_SURCHARGE : BigDecimal.ZERO;
    }
}
