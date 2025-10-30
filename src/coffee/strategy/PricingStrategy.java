package coffee.strategy;

import coffee.model.CoffeeOrder;


public interface PricingStrategy {
    int calculatePrice(CoffeeOrder order);
}
