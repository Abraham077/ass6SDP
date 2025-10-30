package coffee.strategy;

import coffee.model.CoffeeOrder;

import java.time.LocalTime;

public class HappyHourStrategy implements PricingStrategy {

    private final LocalTime start = LocalTime.of(16, 0);
    private final LocalTime end = LocalTime.of(18, 0);

    @Override
    public int calculatePrice(CoffeeOrder order) {
        int base = order.basePricePerCup() * order.quantity();
        LocalTime now = LocalTime.now();
        if (!now.isBefore(start) && !now.isAfter(end)) {
            return (int) (base * 0.8); // скидка 20%
        }
        return base;
    }
}
