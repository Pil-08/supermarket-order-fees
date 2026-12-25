package supermarket;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void ambientFoodPaysByWeightPlusOneCent() {
        assertAmount("0.51", food("5", StorageType.AMBIENT).getDeliveryFee());
    }

    @Test
    void coldFoodPaysMoreForEachKilo() {
        assertAmount("0.60", food("5", StorageType.CHILLED).getDeliveryFee());
        assertAmount("0.75", food("5", StorageType.FROZEN).getDeliveryFee());
    }

    @Test
    void theFeeByWeightCountsAllTheUnits() {
        Product water = new Drink("Water", 6, amount("0.40"), amount("1.5"), false);
        assertAmount("0.90", water.getDeliveryFee());
    }

    @Test
    void onlyGlassPaysTheGlassSurcharge() {
        assertAmount("0.26", oil(true).getDeliveryFee());
        assertAmount("0.21", oil(false).getDeliveryFee());
    }

    @Test
    void onlyAlcoholicDrinksPayTheAlcoholSurcharge() {
        assertAmount("0.80", drink("3", true).getDeliveryFee());
        assertAmount("0.30", drink("3", false).getDeliveryFee());
    }

    @Test
    void appliancesPayAFixedSurcharge() {
        assertAmount("8.00", appliance("60").getDeliveryFee());
    }

    @Test
    void fixedSurchargesAreChargedOncePerLine() {
        Product wine = new Drink("Wine", 4, amount("6"), amount("1"), true);
        assertAmount("0.90", wine.getDeliveryFee());
    }

    @Test
    void anOrderNeverPaysLessThanTheMinimum() {
        assertAmount("5.00", new Order(List.of(drink("3", false))).getDeliveryFee());
    }

    @Test
    void anOrderAboveTheMinimumPaysTheSumOfItsProducts() {
        Order order = new Order(List.of(appliance("60"), drink("3", true)));
        assertAmount("8.80", order.getDeliveryFee());
    }

    @Test
    void theDeliveryFeeIsRoundedToCents() {
        assertEquals(amount("5.13"), new Order(List.of(appliance("31.25"))).getDeliveryFee());
    }

    @Test
    void theTotalAddsProductsAndDelivery() {
        Order order = new Order(List.of(
                new Drink("Water", 6, amount("0.40"), amount("1.5"), false)));
        assertAmount("2.40", order.getPrice());
        assertAmount("7.40", order.getTotal());
    }

    @Test
    void impossibleDataIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Order(List.of()));
        assertThrows(IllegalArgumentException.class,
                () -> new Drink("Water", 0, amount("1"), amount("1"), false));
        assertThrows(IllegalArgumentException.class, () -> drink("-1", false));
    }

    private static Product food(String weightKg, StorageType storage) {
        return new Food("Food", 1, amount("1"), amount(weightKg), storage);
    }

    private static Product oil(boolean glass) {
        return new BottledFood("Oil", 1, amount("1"), amount("2"), StorageType.AMBIENT, glass);
    }

    private static Product drink(String weightKg, boolean alcoholic) {
        return new Drink("Drink", 1, amount("1"), amount(weightKg), alcoholic);
    }

    private static Product appliance(String weightKg) {
        return new Appliance("Appliance", 1, amount("1"), amount(weightKg));
    }

    private static BigDecimal amount(String value) {
        return new BigDecimal(value);
    }

    /** Compares the value only: 5.0 and 5.00 are the same amount. */
    private static void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, amount(expected).compareTo(actual), "expected " + expected + ", got " + actual);
    }
}
