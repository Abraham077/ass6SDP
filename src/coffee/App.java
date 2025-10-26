package coffee;

import coffee.model.CoffeeOrder;
import coffee.service.CoffeePriceCalculator;
import coffee.strategy.*;

public class App {
    public static void main(String[] args) {

        CoffeeOrder order1 = new CoffeeOrder("Alice", "Latte", 2, 800, true);
        CoffeeOrder order2 = new CoffeeOrder("Bob", "Espresso", 6, 600, false);

        CoffeePriceCalculator calculator = new CoffeePriceCalculator(new BasicPricingStrategy());

        System.out.println("=== Coffee Shop Pricing ===");

        System.out.printf("Basic price (Alice): %.2f ₸%n", calculator.calculate(order1));

        calculator.setStrategy(new MemberDiscountStrategy());
        System.out.printf("Member discount (Alice): %.2f ₸%n", calculator.calculate(order1));

        calculator.setStrategy(new LargeOrderDiscountStrategy());
        System.out.printf("Large order discount (Bob): %.2f ₸%n", calculator.calculate(order2));

        calculator.setStrategy(new HappyHourStrategy());
        System.out.printf("Happy Hour price (Alice): %.2f ₸%n", calculator.calculate(order1));
    }
}
