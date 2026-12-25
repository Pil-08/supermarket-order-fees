package supermarket;

import java.math.BigDecimal;

/** How food has to be kept during the delivery, and what that adds to the fee. */
public enum StorageType {

    AMBIENT("0.01", "0.00"),
    CHILLED("0.00", "0.02"),
    FROZEN("0.00", "0.05");

    private final BigDecimal fixedFee;
    private final BigDecimal feePerKg;

    StorageType(String fixedFee, String feePerKg) {
        this.fixedFee = new BigDecimal(fixedFee);
        this.feePerKg = new BigDecimal(feePerKg);
    }

    public BigDecimal getSurcharge(BigDecimal weightKg) {
        return weightKg.multiply(feePerKg).add(fixedFee);
    }
}
