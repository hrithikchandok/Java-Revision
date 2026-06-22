# Observer Pattern

> **Intent:** Define a **one-to-many** dependency so that when one object (the
> Subject) changes state, all its dependents (Observers) are notified and updated
> automatically.

**Type:** Behavioral

## The Problem

A Weather Station produces new readings. Several displays — current conditions,
a digital board, a forecast — all need to refresh when the data changes. You
*could* have the station call each display directly, but then the station is
hard-wired to every display and you must edit it to add a new one.

Observer **decouples** the source of change from the things that react to it.

## The Idea

- The **Subject** keeps a list of observers and exposes
  `register` / `remove` / `notify`.
- Each **Observer** implements a common `update()` so the subject can notify it
  without knowing its concrete type.
- On any state change the subject loops its list and calls `update()`.

## Structure

![Weather Station UML](diagrams/weather-station.png)

| Role | In this example |
|------|-----------------|
| Subject (interface) | `Subject` |
| Concrete Subject | `WeatherData` |
| Observer (interface) | `Observer` |
| Concrete Observers | `WeatherDataDisplay`, `DigitalDisplay` |

## Push vs Pull (the key talking point)

This is the most-asked Observer follow-up. Both ship the "something changed"
signal; they differ in **who decides what data moves**.

| | **Push** | **Pull** (used in the code) |
|---|----------|------------------------------|
| `update()` signature | `update(temp, humidity, pressure)` | `update()` (no args) |
| Who picks the data | Subject pushes everything | Observer pulls only what it needs |
| Coupling | Subject must know what observers want | Observers reach back via getters |
| Best when | Few fields, all observers want them | Observers need different / partial data |

The demo uses **pull**: `notifyObservers()` just signals, and each display calls
`weatherData.getTemperature()` / `getHumidity()` to grab exactly its fields.

```java
// PUSH version would be:
void update(float temperature, float humidity, float pressure);

// PULL version (what we use):
void update(); // then: this.temperature = weatherData.getTemperature();
```

## When to Use

- A change to one object requires changing others, and you don't know how many.
- An object should notify others without being tightly coupled to them.
- Event / subscription systems.

## Trade-offs

- ✅ Loose coupling; add observers without touching the subject (Open/Closed).
- ❌ Notification order isn't guaranteed.
- ❌ Naïve implementations can leak memory (forgotten observers never GC'd) and
  cause cascading updates.

## Real-World Examples

`java.util.Observer`/`Observable` (deprecated, but the textbook one), Swing/AWT
event listeners, RxJava / reactive streams, Spring `ApplicationEvent`,
pub/sub messaging.

## Interview One-Liner

> "Observer is one-to-many notification: the subject holds a list of observers
> and calls `update()` on each when its state changes. Push sends the data;
> **pull** just signals and lets each observer fetch what it needs — better when
> observers want different subsets of the state."
