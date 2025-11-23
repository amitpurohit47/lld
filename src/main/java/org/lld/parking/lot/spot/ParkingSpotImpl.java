package org.lld.parking.lot.spot;

import org.lld.parking.lot.vehicle.Vehicle;

abstract public class ParkingSpotImpl implements ParkingSpot{
    protected Integer spotId;
    private Vehicle vehicle;


    @Override
    public Integer getSpotId() {
        return spotId;
    }

    @Override
    public boolean isOccupied() {
        return vehicle == null;
    }

    @Override
    public boolean occupy(Vehicle vehicle) {
        if ( !isOccupied() ) {
            if ( vehicle.getSize().equals(getSize()) ) {
                this.vehicle = vehicle;
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void vacate() {
        if ( isOccupied() ) {
            vehicle = null;
        }
    }
}
