package coffee.model;

import java.util.Objects;


public final class CoffeeOrder {
    private final String customerName;
    private final String coffeeType;
    private final int quantity;
    private final double basePricePerCup;
    private final boolean isMember;

    public CoffeeOrder(String customerName, String coffeeType, int quantity, double basePricePerCup, boolean isMember) {
        this.customerName = Objects.requireNonNull(customerName);
        this.coffeeType = Objects.requireNonNull(coffeeType);
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        if (basePricePerCup < 0) throw new IllegalArgumentException("Base price < 0");
        this.quantity = quantity;
        this.basePricePerCup = basePricePerCup;
        this.isMember = isMember;
    }

    public String customerName() { return customerName; }
    public String coffeeType() { return coffeeType; }
    public int quantity() { return quantity; }
    public double basePricePerCup() { return basePricePerCup; }
    public boolean isMember() { return isMember; }
}
