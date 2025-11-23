package org.lld.parking.lot.spot;


import org.lld.parking.lot.utils.VehicleSize;
import org.lld.parking.lot.vehicle.Vehicle;

public interface ParkingSpot {
    boolean isOccupied();
    boolean occupy(Vehicle v);
    void vacate();
    VehicleSize getSize();
    Integer getSpotId();
}
