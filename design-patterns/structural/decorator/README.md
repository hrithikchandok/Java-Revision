# Decorator Pattern

> **Intent:** Attach new responsibilities to an object **dynamically** by
> wrapping it. A flexible alternative to subclassing for extending behaviour.

**Type:** Structural

## The Problem

You sell coffee. A drink can have any mix of add-ons: milk, sugar, whip, caramel…
If you model every combination as a subclass — `EspressoWithMilkAndSugar`,
`CappuccinoWithWhipAndCaramel` — you get a **class explosion** (`2ⁿ` classes for
`n` add-ons). Adding one new add-on doubles the work.

## The Idea

A **decorator** wraps a component, *is-a* component itself, and *has-a* component.
Because the wrapper shares the base type, you can stack wrappers in any order and
each one adds its slice of behaviour, delegating the rest to what it wraps.

```
new SugarDecorator(new MilkDecorator(new Espresso()))
        = Espresso, Milk, Sugar
```

## Structure

![Decorator class diagram](class-diagram.png)

```
        ┌──────────────────────┐
        │   Beverage (Component)│  abstract: getDescription(), cost()
        └──────────▲───────────┘
                   │ extends
        ┌──────────┴───────────┐
        │                      │
┌───────────────┐   ┌─────────────────────────┐
│ Espresso      │   │ BeverageDecorator       │  has-a Beverage (the wrapped one)
│ (Concrete)    │   └───────────▲─────────────┘
└───────────────┘               │ extends
                    ┌───────────┴───────────┐
                    │ MilkDecorator         │  cost = wrapped.cost() + 1
                    │ SugarDecorator        │  cost = wrapped.cost() + 2
                    └───────────────────────┘
```

**Key relationship:** the decorator both **extends** the component (is-a) *and*
**holds** a component (has-a). That dual link is what lets wrappers nest.

## Roles

| Role | In this example |
|------|-----------------|
| Component (abstract) | `Beverage` |
| Concrete Component | `Espresso`, `Cappuccino` |
| Base Decorator | `BeverageDecorator` (holds the wrapped `Beverage`) |
| Concrete Decorator | `MilkDecorator`, `SugarDecorator` |

## When to Use

- You need to add/remove responsibilities at **runtime**, per object.
- Subclassing every combination would be impractical.
- You want to follow **Open/Closed**: add behaviour via new decorators, not edits.

## Trade-offs

- ✅ Mix and match behaviours freely; honours the Single Responsibility Principle.
- ❌ Lots of small classes; deep wrapping is hard to debug.
- ❌ A decorator must not depend on the *order* of wrapping if order shouldn't matter.

## Real-World Examples

`java.io` is the textbook case:
`new BufferedReader(new InputStreamReader(new FileInputStream(file)))` — each
wrapper adds behaviour (buffering, decoding) over the stream it wraps.
Also `Collections.unmodifiableList(...)`, `synchronizedList(...)`.

## Interview One-Liner

> "Decorator wraps an object to add behaviour at runtime without subclassing
> every combination. The wrapper *is-a* and *has-a* the component, so wrappers
> stack — exactly how `java.io` streams compose."
