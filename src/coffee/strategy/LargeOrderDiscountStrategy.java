package coffee.strategy;

import coffee.model.CoffeeOrder;


public class LargeOrderDiscountStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(CoffeeOrder order) {
        double base = order.basePricePerCup() * order.quantity();
        if (order.quantity() > 5) {
            return base * 0.9;
        }
        return base;
    }
}
