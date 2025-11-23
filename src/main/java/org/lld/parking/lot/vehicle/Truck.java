package org.lld.parking.lot.vehicle;


import org.lld.parking.lot.ticket.Ticket;
import org.lld.parking.lot.utils.VehicleSize;

public class Truck implements Vehicle {
    private final String numberPlate;
    private final Ticket ticket;

    public Truck(String numberPlate, Ticket ticket) {
        this.numberPlate = numberPlate;
        this.ticket = ticket;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }

    @Override
    public Ticket getTicket() {
        return ticket;
    }

    @Override
    public String getNumberPlate() {
        return numberPlate;
    }
}
