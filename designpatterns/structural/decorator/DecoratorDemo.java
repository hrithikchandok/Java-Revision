package designpatterns.structural.decorator;

/*
 * Decorator Design Pattern — wrap an object to add behaviour at runtime
 * without touching its class or exploding into a subclass per combination.
 *
 * Example: a coffee shop. Start with a Beverage, then wrap it with add-ons
 * (Milk, Sugar). Each wrapper is itself a Beverage, so you can stack any
 * number in any order.
 *
 * Run: java DecoratorDemo.java
 */

// Component — the shared abstraction for both drinks and decorators.
abstract class Beverage {
    public abstract String getDescription();
    public abstract double cost();
}

// Concrete Components — the base drinks you start from.
class Espresso extends Beverage {
    public String getDescription() { return "Espresso"; }
    public double cost()           { return 10.0; }
}

class Cappuccino extends Beverage {
    public String getDescription() { return "Cappuccino"; }
    public double cost()           { return 20.0; }
}

// Base Decorator — IS-A Beverage and HAS-A Beverage it wraps.
// `final` because a wrapper should never re-point to a different drink.
abstract class BeverageDecorator extends Beverage {
    protected final Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

// Concrete Decorators — delegate to the wrapped drink, then add their bit.
class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(Beverage beverage) { super(beverage); }

    public String getDescription() { return beverage.getDescription() + ", Milk"; }
    public double cost()           { return beverage.cost() + 1.0; }
}

class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(Beverage beverage) { super(beverage); }

    public String getDescription() { return beverage.getDescription() + ", Sugar"; }
    public double cost()           { return beverage.cost() + 2.0; }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        // Espresso + Milk + Sugar, built by stacking wrappers.
        Beverage beverage = new Espresso();
        beverage = new MilkDecorator(beverage);
        beverage = new SugarDecorator(beverage);

        System.out.println("Description: " + beverage.getDescription());
        System.out.println("Cost: " + beverage.cost());
    }
}