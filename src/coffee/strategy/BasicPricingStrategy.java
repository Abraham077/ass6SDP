package coffee.strategy;

import coffee.model.CoffeeOrder;


public class BasicPricingStrategy implements PricingStrategy {

    @Override
    public int calculatePrice(CoffeeOrder order) {
        return order.basePricePerCup() * order.quantity();
    }
}
