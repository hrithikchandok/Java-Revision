package lld.parkinglot;

/*
 * Parking Lot — Low Level Design.
 *
 * Requirements modelled here:
 *   - Three vehicle types: Motorcycle, Car, Truck.
 *   - Three spot sizes: SMALL, MEDIUM, LARGE. A vehicle parks in the
 *     smallest spot that fits it (a Car can take MEDIUM or LARGE).
 *   - A ticket is issued on entry and priced by duration on exit.
 *   - park() finds the nearest available fitting spot; unpark() frees it
 *     and returns the fee.
 *
 * Design notes (talk about these in an interview):
 *   - Vehicle is an abstract base; each subtype fixes its VehicleType.
 *   - canFit() lives on the SpotType enum so the matching rule has one home.
 *   - ParkingLot is the high-level manager (could be a Singleton in prod).
 *   - Fee strategy is intentionally simple (flat hourly per type) and is the
 *     natural place to plug in a Strategy pattern later.
 *
 * Run: java ParkingLotDemo.java
 */

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

enum VehicleType {
    MOTORCYCLE, CAR, TRUCK
}

enum SpotType {
    SMALL, MEDIUM, LARGE;

    // The core matching rule, kept in one place.
    boolean canFit(VehicleType vehicle) {
        return switch (vehicle) {
            case MOTORCYCLE -> true;                       // fits anywhere
            case CAR        -> this == MEDIUM || this == LARGE;
            case TRUCK      -> this == LARGE;
        };
    }
}

abstract class Vehicle {
    private final String licensePlate;
    private final VehicleType type;

    protected Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType()    { return type; }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String plate) { super(plate, VehicleType.MOTORCYCLE); }
}

class Car extends Vehicle {
    public Car(String plate) { super(plate, VehicleType.CAR); }
}

class Truck extends Vehicle {
    public Truck(String plate) { super(plate, VehicleType.TRUCK); }
}

class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private Vehicle parkedVehicle; // null == free

    ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    boolean isAvailable() { return parkedVehicle == null; }
    SpotType getSpotType() { return spotType; }
    String getSpotId() { return spotId; }

    boolean canPark(Vehicle vehicle) {
        return isAvailable() && spotType.canFit(vehicle.getType());
    }

    void park(Vehicle vehicle) {
        if (!canPark(vehicle)) {
            throw new IllegalStateException("Spot " + spotId + " cannot take " + vehicle.getType());
        }
        this.parkedVehicle = vehicle;
    }

    void free() { this.parkedVehicle = null; }
}

class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;

    Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
    }

    String getTicketId()       { return ticketId; }
    Vehicle getVehicle()       { return vehicle; }
    ParkingSpot getSpot()      { return spot; }
    LocalDateTime getEntryTime() { return entryTime; }
}

// Simple flat hourly rate per vehicle type. Swap for a Strategy in prod.
class FeeCalculator {
    double calculate(Ticket ticket, LocalDateTime exitTime) {
        long hours = Math.max(1, Duration.between(ticket.getEntryTime(), exitTime).toHours());
        double rate = switch (ticket.getVehicle().getType()) {
            case MOTORCYCLE -> 10.0;
            case CAR        -> 20.0;
            case TRUCK      -> 40.0;
        };
        return hours * rate;
    }
}

class ParkingLot {
    private final List<ParkingSpot> spots = new ArrayList<>();
    private final FeeCalculator feeCalculator = new FeeCalculator();

    void addSpot(ParkingSpot spot) { spots.add(spot); }

    // Find the SMALLEST available spot that fits — keeps big spots for big vehicles.
    Optional<Ticket> park(Vehicle vehicle) {
        return spots.stream()
                .filter(s -> s.canPark(vehicle))
                .min((a, b) -> a.getSpotType().compareTo(b.getSpotType()))
                .map(spot -> {
                    spot.park(vehicle);
                    Ticket ticket = new Ticket(vehicle, spot);
                    System.out.println("Parked " + vehicle.getType() + " (" + vehicle.getLicensePlate()
                            + ") at spot " + spot.getSpotId() + " | ticket " + ticket.getTicketId());
                    return ticket;
                });
    }

    double unpark(Ticket ticket) {
        double fee = feeCalculator.calculate(ticket, LocalDateTime.now());
        ticket.getSpot().free();
        System.out.println("Unparked " + ticket.getVehicle().getLicensePlate()
                + " from spot " + ticket.getSpot().getSpotId() + " | fee = " + fee);
        return fee;
    }

    long availableSpots() {
        return spots.stream().filter(ParkingSpot::isAvailable).count();
    }
}

public class ParkingLotDemo {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        lot.addSpot(new ParkingSpot("S1", SpotType.SMALL));
        lot.addSpot(new ParkingSpot("M1", SpotType.MEDIUM));
        lot.addSpot(new ParkingSpot("L1", SpotType.LARGE));

        System.out.println("Free spots: " + lot.availableSpots());

        Ticket t1 = lot.park(new Motorcycle("KA-01-1111")).orElseThrow();
        Ticket t2 = lot.park(new Car("KA-02-2222")).orElseThrow();
        Ticket t3 = lot.park(new Truck("KA-03-3333")).orElseThrow();

        System.out.println("Free spots: " + lot.availableSpots());

        // No spot left for a second truck (only L1 exists and it's taken).
        Optional<Ticket> t4 = lot.park(new Truck("KA-04-4444"));
        System.out.println("Second truck parked? " + t4.isPresent());

        lot.unpark(t1);
        lot.unpark(t2);
        lot.unpark(t3);
        System.out.println("Free spots: " + lot.availableSpots());
    }
}
