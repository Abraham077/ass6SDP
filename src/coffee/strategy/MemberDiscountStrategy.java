package coffee.strategy;

import coffee.model.CoffeeOrder;


public class MemberDiscountStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(CoffeeOrder order) {
        double base = order.basePricePerCup() * order.quantity();
        if (order.isMember()) {
            return base * 0.85;
        }
        return base;
    }
}
