package supermarket;

import java.math.BigDecimal;

/** Food, which costs more to deliver when it has to stay cold. */
public class Food extends Product {

    private final StorageType storage;

    public Food(String name, int units, BigDecimal unitPrice, BigDecimal unitWeightKg,
                StorageType storage) {
        super(name, units, unitPrice, unitWeightKg);
        this.storage = storage;
    }

    @Override
    protected BigDecimal getSurcharge() {
        return storage.getSurcharge(getWeightKg());
    }
}
