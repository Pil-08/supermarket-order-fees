package supermarket;

import java.math.BigDecimal;

/** One line of an order: a product and how many units of it were bought. */
public abstract class Product {

    private static final BigDecimal FEE_PER_KG = new BigDecimal("0.10");

    private final String name;
    private final int units;
    private final BigDecimal unitPrice;
    private final BigDecimal unitWeightKg;

    protected Product(String name, int units, BigDecimal unitPrice, BigDecimal unitWeightKg) {
        if (units < 1) {
            throw new IllegalArgumentException("units must be at least 1");
        }
        if (unitPrice.signum() < 0 || unitWeightKg.signum() < 0) {
            throw new IllegalArgumentException("price and weight cannot be negative");
        }
        this.name = name;
        this.units = units;
        this.unitPrice = unitPrice;
        this.unitWeightKg = unitWeightKg;
    }

    public String getName() {
        return name;
    }

    public int getUnits() {
        return units;
    }

    public BigDecimal getPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(units));
    }

    public BigDecimal getWeightKg() {
        return unitWeightKg.multiply(BigDecimal.valueOf(units));
    }

    /** Every product pays the same for each kilo, plus the surcharge of its type. */
    public final BigDecimal getDeliveryFee() {
        return getWeightKg().multiply(FEE_PER_KG).add(getSurcharge());
    }

    /** What this type of product adds to the fee by weight. */
    protected abstract BigDecimal getSurcharge();
}
