package coffee.service;

import coffee.model.CoffeeOrder;
import coffee.strategy.PricingStrategy;

import java.util.Objects;


public class CoffeePriceCalculator {

    private PricingStrategy strategy;

    public CoffeePriceCalculator(PricingStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public void setStrategy(PricingStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public int calculate(CoffeeOrder order) {
        return strategy.calculatePrice(order);
    }
}
