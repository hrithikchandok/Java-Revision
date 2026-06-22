# Low Level Design (LLD) Problems

Hands-on OOP design problems — the kind asked in machine-coding / design rounds.
Each folder has a `README.md` (requirements, class breakdown, design decisions,
extension points) and a single runnable `.java` file.

## Problems

| Problem | Patterns / Concepts | Status |
|---------|---------------------|--------|
| [Parking Lot](parking-lot/) | Enums, abstract base, smallest-fit allocation, Strategy seam | ✅ |

## How to Approach Any LLD Problem

1. **Clarify scope.** Ask about scale, must-have vs nice-to-have features. State
   assumptions explicitly.
2. **Find the nouns and verbs.** Nouns → classes/entities. Verbs → methods.
3. **Draw relationships.** Is-a (inheritance) vs has-a (composition). Prefer
   composition.
4. **Apply SOLID.** One responsibility per class; depend on interfaces.
5. **Isolate the things that change** (pricing, matching rules) behind their own
   class/method — that's where Strategy/Factory plug in later.
6. **Name extension points** even if you don't build them. Shows seniority.

> More problems coming: Elevator System, Snake & Ladder, Splitwise, Rate Limiter,
> Library Management, Vending Machine, Tic-Tac-Toe.
