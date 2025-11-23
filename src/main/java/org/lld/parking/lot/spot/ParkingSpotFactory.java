package org.lld.parking.lot.spot;


import org.lld.parking.lot.utils.VehicleSize;

public interface ParkingSpotFactory {
    ParkingSpot createParkingSpot(VehicleSize vehicleSize, Integer spotId);
}
