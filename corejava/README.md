# Core Java

Fundamentals worth keeping sharp for interviews. Notes + small runnable examples.
This section is growing — examples land in topic folders as they're written.

## Examples

| Topic | File |
|-------|------|
| Varargs | [`basics/VarargsDemo.java`](basics/VarargsDemo.java) |

## Quick Reference (interview cheat-sheet)

### OOP Pillars
- **Encapsulation** — hide state behind methods (`private` fields + getters/setters).
- **Inheritance** — `is-a`; reuse via a base class. Prefer composition where you can.
- **Polymorphism** — one interface, many implementations (overriding = runtime,
  overloading = compile-time).
- **Abstraction** — expose *what*, hide *how* (interfaces / abstract classes).

### `==` vs `.equals()`
- `==` compares **references** (same object?).
- `.equals()` compares **value** (overridable). Override `hashCode()` whenever you
  override `equals()` — collections rely on the contract.

### Checked vs Unchecked Exceptions
- **Checked** (`IOException`) — must be declared/caught; recoverable conditions.
- **Unchecked** (`RuntimeException`, `NullPointerException`) — programming bugs.

### `final` / `finally` / `finalize`
- `final` — constant variable / non-overridable method / non-extendable class.
- `finally` — block that always runs after try/catch.
- `finalize` — deprecated GC hook; don't use it.

### Collections at a glance
| Need | Use |
|------|-----|
| Ordered, indexed, fast random access | `ArrayList` |
| Frequent insert/remove at ends | `LinkedList` / `ArrayDeque` |
| Unique elements | `HashSet` (no order) / `TreeSet` (sorted) |
| Key → value | `HashMap` (no order) / `TreeMap` (sorted) / `LinkedHashMap` (insertion order) |
| Thread-safe map | `ConcurrentHashMap` |

### Concurrency basics
- `synchronized` / `volatile` / `Lock` — mutual exclusion & visibility.
- `Runnable` vs `Callable` (returns a value, throws).
- `ExecutorService` over raw `Thread`.

> Topics to expand here: Strings & immutability, Generics, Streams & lambdas,
> JVM memory model & GC, equals/hashCode deep dive, multithreading.
