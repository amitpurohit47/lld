package org.lld.parking.lot.ticket;

import org.lld.parking.lot.spot.ParkingSpot;
import org.lld.parking.lot.vehicle.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public interface Ticket {
    String getTicketId();
    ParkingSpot getParkingSpot();
    Vehicle getVehicle();
    Duration getDuration();
    void setExitTime(LocalDateTime exitTime);
}
