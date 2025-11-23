package org.lld.parking.lot.spot;


import org.lld.parking.lot.utils.VehicleSize;

public class LargeParkingSpotImpl extends ParkingSpotImpl{

    public LargeParkingSpotImpl(Integer spotId) {
        this.spotId = spotId;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.LARGE;
    }
}
