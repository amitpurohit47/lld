package org.lld.parking.lot.spot;


import org.lld.parking.lot.utils.VehicleSize;

public class MediumParkingSpotImpl extends ParkingSpotImpl {

    public MediumParkingSpotImpl(Integer spotId) {
        this.spotId = spotId;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.MEDIUM;
    }
}
