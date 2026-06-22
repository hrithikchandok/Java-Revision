<h1 align="center">☕ Java Revision</h1>

<p align="center">
  <b>A clean, interview-focused guide to Core Java, Design Patterns & Low Level Design.</b><br>
  Theory + runnable code for every topic — built as my personal reference for interviews.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Focus-LLD%20%26%20Design%20Patterns-blue" alt="Focus">
  <img src="https://img.shields.io/badge/Format-Theory%20%2B%20Code-green" alt="Format">
</p>

---

## 📌 What's Inside

Every topic follows the same simple rule:

> **One folder = a `README.md` (the theory) + a runnable `.java` file (the code).**

No clutter, no half-finished experiments — just the stuff worth revising.

```
Java-Revision/
├── core-java/              # Language fundamentals + cheat-sheets
├── design-patterns/        # GoF patterns, grouped by category
│   ├── creational/         #   Singleton, Factory (Simple/Method/Abstract)
│   ├── structural/         #   Decorator
│   └── behavioral/         #   Observer
├── lld/                    # Low Level Design problems
│   └── parking-lot/
└── tools/                  # Helper scripts (UML rendering)
```

## 🗺️ Contents

### 🎨 Design Patterns → [`design-patterns/`](design-patterns/)

| Pattern | Category | Theory | Code |
|---------|----------|--------|------|
| [Singleton](design-patterns/creational/singleton/) | Creational | [📖](design-patterns/creational/singleton/README.md) | `SingletonDemo.java` |
| [Factory](design-patterns/creational/factory/) (Simple · Method · Abstract) | Creational | [📖](design-patterns/creational/factory/README.md) | 3 demos |
| [Decorator](design-patterns/structural/decorator/) | Structural | [📖](design-patterns/structural/decorator/README.md) | `DecoratorDemo.java` |
| [Observer](design-patterns/behavioral/observer/) | Behavioral | [📖](design-patterns/behavioral/observer/README.md) | `ObserverDemo.java` |

### 🏗️ Low Level Design → [`lld/`](lld/)

| Problem | Theory | Code |
|---------|--------|------|
| [Parking Lot](lld/parking-lot/) | [📖](lld/parking-lot/README.md) | `ParkingLotDemo.java` |

### 📚 Core Java → [`core-java/`](core-java/)

Fundamentals, cheat-sheets, and small examples (OOP, collections, concurrency…).

## 🚀 Running the Code

Everything is a single self-contained file. With **Java 11+** you can run any
example directly — no build step:

```bash
java design-patterns/creational/singleton/SingletonDemo.java
java lld/parking-lot/ParkingLotDemo.java
```

Each file has a `Run:` line in its header comment.

## 🧭 How I Use This Repo

- **Before an interview** → skim the pattern `README`s; each ends with an
  *interview one-liner* and trade-offs.
- **While practising** → run the demo, tweak it, re-run.
- **For LLD rounds** → read the design-decisions + extension-points sections.

## 🛠️ Tools

`tools/uml.sh` renders any PlantUML `.puml` to PNG (used for the diagrams in the
pattern folders). Requires [PlantUML](https://plantuml.com/).

```bash
./tools/uml.sh diagram.puml
```

## 🗓️ Roadmap

- [ ] More patterns: Builder, Strategy, Adapter, Proxy, Command, Facade, Template Method
- [ ] More LLD: Elevator, Snake & Ladder, Splitwise, Rate Limiter, Vending Machine
- [ ] Core Java deep-dives: Streams, Generics, JVM memory & GC, Concurrency

---

<p align="center"><i>Maintained as a living revision guide. Contributions to my future self welcome. 🙂</i></p>
