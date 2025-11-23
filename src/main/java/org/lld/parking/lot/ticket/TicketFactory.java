package org.lld.parking.lot.ticket;


import org.lld.parking.lot.spot.ParkingSpot;
import org.lld.parking.lot.vehicle.Vehicle;

public interface TicketFactory {
    Ticket generateTicket(Vehicle vehicle, ParkingSpot parkingSpot);
}
