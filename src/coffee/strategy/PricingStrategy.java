package coffee.strategy;

import coffee.model.CoffeeOrder;


public interface PricingStrategy {
    double calculatePrice(CoffeeOrder order);
}
