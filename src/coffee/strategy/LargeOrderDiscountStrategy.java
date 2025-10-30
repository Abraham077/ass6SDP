package coffee.strategy;

import coffee.model.CoffeeOrder;


public class LargeOrderDiscountStrategy implements PricingStrategy {

    @Override
    public int calculatePrice(CoffeeOrder order) {
        int base = order.basePricePerCup() * order.quantity();
        if (order.quantity() > 5) {
            return (int) (base * 0.9);
        }
        return base;
    }
}
