package designpatterns.creational.factory.factorymethod;

/*
 * Factory Method Pattern — define a creator interface with an abstract
 * createX() method; let each subclass decide which concrete product to build.
 *
 * Example: two burger franchises (KING, SINGH). Both share the ordering flow
 * (orderBurger) but each builds its own menu. Adding a third franchise means
 * adding a NEW subclass, not editing existing code -> Open/Closed friendly.
 *
 * Run: java FactoryMethodDemo.java
 */

interface Burger {
    void prepare();
}

// KING franchise products
class ChickenBurger implements Burger {
    public void prepare() { System.out.println("Preparing Chicken Burger"); }
}
class MuttonBurger implements Burger {
    public void prepare() { System.out.println("Preparing Mutton Burger"); }
}
class BeefBurger implements Burger {
    public void prepare() { System.out.println("Preparing Beef Burger"); }
}

// SINGH franchise products
class CheeseBurger implements Burger {
    public void prepare() { System.out.println("Preparing Cheese Burger"); }
}
class PaneerBurger implements Burger {
    public void prepare() { System.out.println("Preparing Paneer Burger"); }
}
class AlooBurger implements Burger {
    public void prepare() { System.out.println("Preparing Aloo Burger"); }
}

// Creator — owns the shared workflow, defers the actual creation to subclasses.
abstract class BurgerFactory {
    // The "factory method".
    public abstract Burger createBurger(String type);

    public void orderBurger(String type) {
        Burger burger = createBurger(type);
        if (burger != null) {
            burger.prepare();
        } else {
            System.out.println("Sorry, we don't serve " + type + " here.");
        }
    }
}

// Concrete Creators
class KingFactory extends BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("Chicken")) return new ChickenBurger();
        if (type.equalsIgnoreCase("Mutton"))  return new MuttonBurger();
        if (type.equalsIgnoreCase("Beef"))    return new BeefBurger();
        return null;
    }
}

class SinghFactory extends BurgerFactory {
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("Cheese")) return new CheeseBurger();
        if (type.equalsIgnoreCase("Paneer")) return new PaneerBurger();
        if (type.equalsIgnoreCase("Aloo"))   return new AlooBurger();
        return null;
    }
}

public class FactoryMethodDemo {
    public static void main(String[] args) {
        System.out.println("--- Ordering at KING ---");
        BurgerFactory king = new KingFactory();
        king.orderBurger("Chicken");
        king.orderBurger("cheese"); // not on KING's menu -> handled gracefully

        System.out.println("\n--- Ordering at SINGH ---");
        BurgerFactory singh = new SinghFactory();
        singh.orderBurger("cheese");
        singh.orderBurger("paneer");
        singh.orderBurger("aloo");
    }
}
