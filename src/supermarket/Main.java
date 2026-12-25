package supermarket;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

/** Prints the bill of a sample order. */
public class Main {

    public static void main(String[] args) {
        Order order = new Order(List.of(
                new BottledFood("Milk 1 l", 6, amount("0.95"), amount("1.05"),
                        StorageType.CHILLED, false),
                new BottledFood("Olive oil 750 ml", 2, amount("8.40"), amount("1.20"),
                        StorageType.AMBIENT, true),
                new Food("Frozen peas 1 kg", 3, amount("2.10"), amount("1.00"),
                        StorageType.FROZEN),
                new Drink("Red wine 750 ml", 2, amount("6.50"), amount("1.25"), true),
                new Appliance("Microwave oven", 1, amount("89.90"), amount("12.50"))));

        for (Product product : order.getProducts()) {
            print("%2d x %-18s %8.2f   delivery %.3f%n", product.getUnits(), product.getName(),
                    product.getPrice(), product.getDeliveryFee());
        }
        print("%nProducts %8.2f EUR%n", order.getPrice());
        print("Delivery %8.2f EUR%n", order.getDeliveryFee());
        print("Total    %8.2f EUR%n", order.getTotal());
    }

    private static void print(String format, Object... values) {
        System.out.printf(Locale.ROOT, format, values);
    }

    private static BigDecimal amount(String value) {
        return new BigDecimal(value);
    }
}
