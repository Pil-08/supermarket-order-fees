package supermarket;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** The products of one delivery and what the customer pays for them. */
public class Order {

    private static final BigDecimal MINIMUM_DELIVERY_FEE = new BigDecimal("5.00");

    private final List<Product> products;

    public Order(List<Product> products) {
        if (products.isEmpty()) {
            throw new IllegalArgumentException("an order needs at least one product");
        }
        this.products = List.copyOf(products);
    }

    public List<Product> getProducts() {
        return products;
    }

    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        for (Product product : products) {
            price = price.add(product.getPrice());
        }
        return toCents(price);
    }

    /** The fees of all the products together, never below the minimum. */
    public BigDecimal getDeliveryFee() {
        BigDecimal fee = BigDecimal.ZERO;
        for (Product product : products) {
            fee = fee.add(product.getDeliveryFee());
        }
        return toCents(fee.max(MINIMUM_DELIVERY_FEE));
    }

    public BigDecimal getTotal() {
        return getPrice().add(getDeliveryFee());
    }

    private static BigDecimal toCents(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}
