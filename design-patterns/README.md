# Design Patterns

Reusable solutions to recurring design problems, grouped into the three classic
[Gang of Four](https://en.wikipedia.org/wiki/Design_Patterns) categories.

Every pattern folder has:
- **`README.md`** — theory: intent, problem, structure, when to use, trade-offs,
  real-world examples, and an interview one-liner.
- **A runnable `.java` file** — a small, commented, working example.

## Categories

| Category | What it's about |
|----------|-----------------|
| **Creational** | How objects get created (decouple construction from use). |
| **Structural** | How objects/classes compose into bigger structures. |
| **Behavioral** | How objects communicate and distribute responsibility. |

## Catalogue

### Creational
| Pattern | Idea | Code |
|---------|------|------|
| [Singleton](creational/singleton/) | Exactly one instance, globally reachable | `SingletonDemo.java` |
| [Factory](creational/factory/) (Simple / Method / Abstract) | Decouple object creation from the client | 3 demos |

### Structural
| Pattern | Idea | Code |
|---------|------|------|
| [Decorator](structural/decorator/) | Add behaviour by wrapping, at runtime | `DecoratorDemo.java` |

### Behavioral
| Pattern | Idea | Code |
|---------|------|------|
| [Observer](behavioral/observer/) | One-to-many auto-notification on state change | `ObserverDemo.java` |

## SOLID — the principles behind the patterns

| | Principle | One line |
|---|-----------|----------|
| **S** | Single Responsibility | A class should have one reason to change. |
| **O** | Open/Closed | Open for extension, closed for modification. |
| **L** | Liskov Substitution | Subtypes must be usable through the base type. |
| **I** | Interface Segregation | Many small interfaces beat one fat one. |
| **D** | Dependency Inversion | Depend on abstractions, not concretions. |

## Run any example

```bash
# Java 11+ runs a single source file directly — no compile step.
java design-patterns/creational/singleton/SingletonDemo.java
```

> Coming next: Builder, Adapter, Strategy, Command, Proxy, Facade, Template Method.
