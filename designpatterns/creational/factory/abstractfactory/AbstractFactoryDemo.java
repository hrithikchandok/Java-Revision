package designpatterns.creational.factory.abstractfactory;

/*
 * Abstract Factory Pattern — a factory that builds a FAMILY of related
 * products that are meant to be used together, guaranteeing they match.
 *
 * Factory Method builds ONE product. Abstract Factory builds a SET
 * (here: Burger + GarlicBread) so you never mix a veg burger with
 * non-veg garlic bread.
 *
 * Note: the factory ONLY creates. Business logic (ordering) lives in the
 * client (FoodOrderingSystem) — keep creation and behaviour separate.
 *
 * Run: java AbstractFactoryDemo.java
 */

interface Burger {
    void prepare();
}

interface GarlicBread {
    void cook();
}

// SINGH (veg) products
class VegBurger implements Burger {
    public void prepare() { System.out.println("Prep Veg Singh Burger"); }
}
class VegGarlicBread implements GarlicBread {
    public void cook() { System.out.println("Cook Veg Singh Garlic Bread"); }
}

// KING (non-veg) products
class NonVegBurger implements Burger {
    public void prepare() { System.out.println("Prep Non-Veg King Burger"); }
}
class NonVegGarlicBread implements GarlicBread {
    public void cook() { System.out.println("Cook Non-Veg King Garlic Bread"); }
}

// Abstract Factory — declares creators for the whole product family.
abstract class MealFactory {
    public abstract Burger createBurger();
    public abstract GarlicBread createGarlicBread();
    public abstract String getName();
}

class KingFactory extends MealFactory {
    public Burger createBurger()           { return new NonVegBurger(); }
    public GarlicBread createGarlicBread() { return new NonVegGarlicBread(); }
    public String getName()                { return "King Factory"; }
}

class SinghFactory extends MealFactory {
    public Burger createBurger()           { return new VegBurger(); }
    public GarlicBread createGarlicBread() { return new VegGarlicBread(); }
    public String getName()                { return "Singh Factory"; }
}

// Client — receives a factory and works only against the abstractions.
class FoodOrderingSystem {
    private final MealFactory factory;

    FoodOrderingSystem(MealFactory factory) {
        this.factory = factory;
    }

    void orderMeal() {
        Burger burger = factory.createBurger();
        GarlicBread garlic = factory.createGarlicBread();
        burger.prepare();
        garlic.cook();
        System.out.println("Ordered from: " + factory.getName());
    }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        System.out.println("Welcome to King Burgers");
        new FoodOrderingSystem(new KingFactory()).orderMeal();

        System.out.println("\nWelcome to Singh Burgers");
        new FoodOrderingSystem(new SinghFactory()).orderMeal();
    }
}
