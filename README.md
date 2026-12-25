# supermarket-order-fees

Works out what a supermarket charges to deliver an order. An object-oriented programming exercise in Java.

Every product pays for its weight, plus a surcharge for a glass bottle, cold storage, alcohol or being an appliance.

## The rules

An order is a list of lines, and each line is a product and how many units of it. The delivery fee of a line is:

| Product | Fee |
|---|---|
| Any product | 0.10 EUR per kg |
| Food, ambient | + 0.01 EUR |
| Food, chilled | + 0.02 EUR per kg |
| Food, frozen | + 0.05 EUR per kg |
| Bottled food in glass | + 0.05 EUR |
| Drink with alcohol | + 0.50 EUR |
| Appliance | + 2.00 EUR |

The fixed amounts are charged once per line, however many units it has. An order pays at least 5.00 EUR of delivery. Prices and weights cannot be negative, and an empty order is rejected.

## How it is built

- `Product` is abstract. It works out the part every product shares, the weight, and leaves the surcharge to each subclass. `getDeliveryFee()` is final, so a new kind of product can add a surcharge but cannot skip the weight.
- `StorageType` is an enum in which each constant knows its own surcharge, instead of a `switch` somewhere else.
- `Order` keeps the lines, applies the minimum fee and adds everything up.
- Money is `BigDecimal` from start to finish. The products and the delivery are added up exactly, and each of the two totals is rounded to cents at the end. With `double`, small errors add up from line to line.

## Run it

It needs a JDK; I tested it with version 21.

```
javac -d out src/supermarket/*.java
java -cp out supermarket.Main
```

It prints a sample order:

```
 6 x Milk 1 l               5.70   delivery 0.756
 2 x Olive oil 750 ml      16.80   delivery 0.300
 3 x Frozen peas 1 kg       6.30   delivery 0.450
 2 x Red wine 750 ml       13.00   delivery 0.750
 1 x Microwave oven        89.90   delivery 3.250

Products   131.70 EUR
Delivery     5.51 EUR
Total      137.21 EUR
```

The tests are in `test/`, written with JUnit 5. Run them from an IDE with JUnit 5 set up.

## License

[MIT](LICENSE)
