package org.lld.parking.lot;

import org.lld.parking.lot.fare.Fare;
import org.lld.parking.lot.fare.FareStrategy;
import org.lld.parking.lot.spot.ParkingSpot;
import org.lld.parking.lot.ticket.Ticket;
import org.lld.parking.lot.ticket.TicketFactory;
import org.lld.parking.lot.vehicle.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    private List<ParkingSpot> parkingSpots;
    private Integer capacity;
    private Map<Ticket, Vehicle> ticketVehicleMap;
    private TicketFactory ticketFactory;
    private FareStrategy fareStrategy;
    private final Object lock = new Object();

    public ParkingLot(List<ParkingSpot> parkingSpots, Integer capacity, TicketFactory ticketFactory, FareStrategy fareStrategy) {
        this.capacity = capacity;
        this.ticketFactory = ticketFactory;
        this.fareStrategy = fareStrategy;
        this.parkingSpots = parkingSpots;
        ticketVehicleMap = new HashMap<>();
    }

    public boolean park(Vehicle vehicle) {
        if ( parkingSpots.size() == capacity ) {
            return false;
        }

        ParkingSpot parkingSpot = findSpot(vehicle);
        if ( parkingSpot != null ) {
            boolean parked = false;
            synchronized (lock) {
                parked = parkingSpot.occupy(vehicle);
                if ( parked ) {
                    Ticket ticket = ticketFactory.generateTicket(vehicle, parkingSpot);
                    ticketVehicleMap.put(ticket, vehicle);
                }
            }

            return parked;
        }

        return false;
    }

    public Fare unpark(Vehicle vehicle) {
        Fare fare;
        if ( ticketVehicleMap.containsKey(vehicle.getTicket()) ) {
            Ticket ticket = vehicle.getTicket();
            ParkingSpot parkingSpot = ticket.getParkingSpot();
            parkingSpot.vacate();
            fare = fareStrategy.calculateFare(vehicle);
            return fare;
        }
        return null;
    }

    private ParkingSpot findSpot(Vehicle vehicle) {
        return parkingSpots.stream()
                .filter(spot -> spot.getSize().equals(vehicle.getSize()))
                .filter(spot -> !spot.isOccupied())
                .findFirst()
                .orElse(null);
    }
}
