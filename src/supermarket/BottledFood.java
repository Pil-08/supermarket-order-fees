package supermarket;

import java.math.BigDecimal;

/** Food in a bottle or a jar, which pays a little more if it is made of glass. */
public class BottledFood extends Food {

    private static final BigDecimal GLASS_SURCHARGE = new BigDecimal("0.05");

    private final boolean glass;

    public BottledFood(String name, int units, BigDecimal unitPrice, BigDecimal unitWeightKg,
                       StorageType storage, boolean glass) {
        super(name, units, unitPrice, unitWeightKg, storage);
        this.glass = glass;
    }

    @Override
    protected BigDecimal getSurcharge() {
        BigDecimal surcharge = super.getSurcharge();
        return glass ? surcharge.add(GLASS_SURCHARGE) : surcharge;
    }
}
