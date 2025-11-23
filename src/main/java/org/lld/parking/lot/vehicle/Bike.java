package org.lld.parking.lot.vehicle;


import org.lld.parking.lot.ticket.Ticket;
import org.lld.parking.lot.utils.VehicleSize;

public class Bike implements Vehicle{

    private final String numberPlate;
    private final Ticket ticket;

    public Bike(String numberPlate, Ticket ticket) {
        this.numberPlate = numberPlate;
        this.ticket = ticket;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }

    @Override
    public String getNumberPlate() {
        return numberPlate;
    }

    @Override
    public Ticket getTicket() {
        return ticket;
    }

}
