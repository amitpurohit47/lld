package org.lld.parking.lot.ticket;


import org.lld.parking.lot.spot.ParkingSpot;
import org.lld.parking.lot.vehicle.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class TicketImpl implements Ticket {

    protected String ticketId;
    protected ParkingSpot parkingSpot;
    protected Vehicle vehicle;
    protected LocalDateTime entryTime;
    protected LocalDateTime exitTime;

    public TicketImpl(Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        ticketId = "LOT_" + vehicle.getNumberPlate() + "_" + parkingSpot.getSpotId();
    }

    @Override
    public String getTicketId() {
        return ticketId;
    }

    @Override
    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    @Override
    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public Duration getDuration() {
        return Duration.between(entryTime, exitTime);
    }

    @Override
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

}
