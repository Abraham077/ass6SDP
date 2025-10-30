package coffee.strategy;

import coffee.model.CoffeeOrder;


public class MemberDiscountStrategy implements PricingStrategy {

    @Override
    public int calculatePrice(CoffeeOrder order) {
        int base = order.basePricePerCup() * order.quantity();
        if (order.isMember()) {
            return (int) (base * 0.85);
        }
        return base;
    }
}
