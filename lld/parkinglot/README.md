# Parking Lot — Low Level Design

A classic LLD interview problem. The goal isn't a perfect system — it's showing
clean OOP modelling, sensible class boundaries, and where you'd extend later.

## Requirements (the ones modelled here)

1. Three vehicle types: **Motorcycle, Car, Truck**.
2. Three spot sizes: **SMALL, MEDIUM, LARGE**. A vehicle parks in the **smallest
   spot that fits** it (a Car fits MEDIUM or LARGE; a Motorcycle fits anything).
3. Issue a **ticket** on entry; price it by **duration** on exit.
4. `park()` finds the nearest fitting free spot; `unpark()` frees it and returns
   the fee.

> Always **state your assumptions out loud** in the interview and ask which
> requirements matter — multi-floor? payments? reservations? The interviewer is
> grading how you scope, not whether you guessed their hidden spec.

## Core Classes

| Class | Responsibility |
|-------|----------------|
| `VehicleType` (enum) | MOTORCYCLE / CAR / TRUCK |
| `SpotType` (enum) | SMALL / MEDIUM / LARGE + `canFit()` rule |
| `Vehicle` (abstract) + subclasses | a vehicle knows its plate and type |
| `ParkingSpot` | one spot; tracks occupancy, parks/frees a vehicle |
| `Ticket` | id, vehicle, spot, entry time |
| `FeeCalculator` | duration × per-type rate |
| `ParkingLot` | the manager — find spot, park, unpark, count free |

## Key Design Decisions (talk about these)

- **`canFit()` lives on `SpotType`.** The "which vehicle fits which spot" rule
  has exactly one home, so adding a rule means editing one enum, not scattered
  `if`s.
- **Vehicle is abstract.** Each subclass fixes its own `VehicleType` in the
  constructor — you can't build a `Car` with `TRUCK` type.
- **Smallest-fit allocation.** `park()` picks the smallest available fitting spot
  so you don't waste a LARGE spot on a motorcycle.
- **Fee is isolated in `FeeCalculator`.** This is the natural seam for a
  **Strategy pattern** (flat / hourly / day-pass / surge) — call that out as the
  extension point.
- **`ParkingLot` could be a Singleton** in a real system (one lot per process).

## Extension Points (mention, don't necessarily build)

- Multiple **floors/levels** → add a `Level` class holding spots; lot aggregates levels.
- **Payment** processing & receipts → `Payment` + gateway interface.
- **Spot finding** at scale → per-type free-spot queues instead of scanning a list
  (O(1) allocation vs O(n)).
- **Concurrency** → many entry gates parking at once needs locking / atomic spot
  claim so two cars don't grab the same spot.
- **Reservations**, EV charging spots, handicap spots.

## Run

```bash
java ParkingLotDemo.java
```

Sample output shows a motorcycle, car, and truck parking into S1/M1/L1, a second
truck being rejected (no large spot left), then everything unparking with fees.

## Interview Checklist

- [ ] Clarify scope before coding (floors? payment? real-time?).
- [ ] Identify nouns → classes, verbs → methods.
- [ ] Put rules (fit, fee) behind one method/class each.
- [ ] Name your extension points and the patterns that fit them.
