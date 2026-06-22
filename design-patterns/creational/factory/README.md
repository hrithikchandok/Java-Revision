# Factory Patterns

> **Intent:** Move object creation out of the client so the client depends on
> **abstractions**, not on concrete `new` calls.

**Type:** Creational

This folder holds the three things people loosely call "factory", from simplest
to most powerful. Knowing the difference is a common interview question.

| Variant | What it builds | OCP-friendly? | Folder |
|---------|----------------|---------------|--------|
| Simple Factory | one product, chosen by `if/else` | ❌ edit to extend | `simple-factory/` |
| Factory Method | one product, chosen by **subclass** | ✅ add a subclass | `factory-method/` |
| Abstract Factory | a **family** of related products | ✅ add a factory | `abstract-factory/` |

---

## 1. Simple Factory (`simple-factory/`)

Not a real GoF pattern — just a helper class with a `create()` method holding a
`switch`/`if-else`.

```java
Vehicle v = factory.createVehicle("CAR");
```

**Problem:** every new product type means **editing** `createVehicle()`. That
violates the **Open/Closed Principle** (open for extension, closed for
modification). Good enough for small, stable type sets.

## 2. Factory Method (`factory-method/`)

> Define an interface for creating an object, but let **subclasses decide** which
> class to instantiate.

A `BurgerFactory` defines the abstract `createBurger()` and the shared
`orderBurger()` workflow. Each franchise (`KingFactory`, `SinghFactory`) is a
subclass that builds its own menu.

```java
BurgerFactory king = new KingFactory();
king.orderBurger("Chicken");
```

**Why it's better:** to add a "PizzaFactory" you write a **new subclass** — you
never touch existing factories. The base class owns the *process*; subclasses own
the *creation*.

## 3. Abstract Factory (`abstract-factory/`)

> Provide an interface for creating **families of related objects** without
> specifying their concrete classes.

A `MealFactory` builds a whole matching set — `Burger` **and** `GarlicBread`.
`KingFactory` makes the non-veg family, `SinghFactory` the veg family. You can
never accidentally mix a veg burger with non-veg garlic bread.

```java
new FoodOrderingSystem(new SinghFactory()).orderMeal(); // veg burger + veg bread
```

**Key distinction:** Factory Method makes **one** product; Abstract Factory makes
a **family** of products designed to work together.

> Note: in the demo the factory **only creates**. The ordering/business logic
> lives in the client `FoodOrderingSystem`. Keeping creation separate from
> behaviour is the clean way to structure it.

---

## Factory Method vs Abstract Factory (the classic question)

| | Factory Method | Abstract Factory |
|---|----------------|------------------|
| Granularity | one product | family of products |
| Mechanism | inheritance (subclass overrides a method) | composition (client holds a factory object) |
| Add a variant | new creator subclass | new factory implementing all creators |

## When to Use

- The client shouldn't know/decide the concrete class to instantiate.
- You want to add new product types without editing existing code (Method/Abstract).
- Products come in matched families that must stay consistent (Abstract Factory).

## Real-World Examples

`java.util.Calendar.getInstance()`, `NumberFormat.getInstance()` (Simple/Static),
`Collection.iterator()` (Factory Method), JDBC / UI toolkit families
(Abstract Factory).

## Interview One-Liner

> "Simple Factory centralises a `switch` but breaks OCP. Factory Method defers
> the choice to a subclass via inheritance. Abstract Factory builds a *family*
> of related products via composition — think cross-platform UI widget sets."
