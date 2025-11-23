package org.lld.parking.lot.ticket;

import org.lld.parking.lot.spot.ParkingSpot;
import org.lld.parking.lot.vehicle.Vehicle;

import java.time.LocalDateTime;

public class BasicTicketFactory implements TicketFactory{

    @Override
    public Ticket generateTicket(Vehicle vehicle, ParkingSpot parkingSpot) {
        return new TicketImpl(vehicle, parkingSpot, LocalDateTime.now());
    }
}
