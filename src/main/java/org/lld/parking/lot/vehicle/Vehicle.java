package org.lld.parking.lot.vehicle;


import org.lld.parking.lot.ticket.Ticket;
import org.lld.parking.lot.utils.VehicleSize;

public interface Vehicle {
    VehicleSize getSize();
    String getNumberPlate();
    Ticket getTicket();
}
