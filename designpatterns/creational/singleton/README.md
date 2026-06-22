# Singleton Pattern

> **Intent:** Ensure a class has **exactly one instance** and provide a global point of access to it.

**Type:** Creational

## The Problem

Some things should exist only once in a process — a configuration registry, a
logging service, a database connection pool, a thread pool. If callers `new` it
freely you get duplicated state, wasted resources, and inconsistent behaviour.

Singleton solves two things at once:
1. Guarantee a single instance.
2. Give everyone a single, well-known way to reach it.

## How

- Make the constructor `private` so nobody can `new` it.
- Hold the one instance in a `static` field.
- Expose it through a `static getInstance()`.

## The Six Implementations (in `SingletonDemo.java`)

| # | Approach | Lazy? | Thread-safe? | Notes |
|---|----------|-------|--------------|-------|
| 1 | **Eager** | ❌ | ✅ (JVM) | Built at class load. Simple. Wastes memory if unused. |
| 2 | **Lazy** | ✅ | ❌ | Two threads can create two objects. Single-thread only. |
| 3 | **Synchronized method** | ✅ | ✅ | Correct but locks on *every* call → slow. |
| 4 | **Double-Checked Locking** | ✅ | ✅ | Locks only on first creation. Needs `volatile`. |
| 5 | **Bill Pugh (holder idiom)** | ✅ | ✅ | Lazy + thread-safe, **no locking**. ⭐ default choice. |
| 6 | **Enum** | ❌ | ✅ | Serialization & reflection safe for free. *Effective Java* favourite. |

### Why `volatile` in Double-Checked Locking?

`instance = new DoubleLockSingleton()` is **not atomic** — it (1) allocates
memory, (2) runs the constructor, (3) assigns the reference. The JVM may reorder
(1)→(3)→(2). Without `volatile`, another thread could see a non-null but
**half-constructed** object. `volatile` forbids that reordering and guarantees
visibility across threads.

### Why Bill Pugh is the everyday pick

The inner `SingletonHelper` class is **not loaded until `getInstance()` is first
called**. Class initialization is guaranteed thread-safe by the JVM spec, so you
get laziness and safety with zero synchronization cost.

## When to Use

- Exactly one instance must coordinate actions across the system.
- The single instance needs a global access point.

## Trade-offs / Watch Out

- ❌ Acts as a **global variable** → hidden dependencies, harder unit testing.
- ❌ Can mask bad design (overuse is an anti-pattern).
- ❌ Breaks under serialization & reflection unless you use **enum**.
- ✅ Prefer **dependency injection** over Singleton where you can — it keeps
  things testable while still ensuring one instance via the DI container.

## Real-World Examples

`java.lang.Runtime`, `java.awt.Desktop`, Spring beans (singleton scope by
default), logger factories.

## Interview One-Liner

> "Private constructor + static accessor. I default to the **Bill Pugh holder
> idiom** for lazy, lock-free thread safety, or an **enum** when I need
> serialization and reflection safety."
