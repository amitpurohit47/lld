package org.lld.parking.lot.spot;

import org.lld.parking.lot.utils.VehicleSize;

public class SmallParkingSpotImpl extends ParkingSpotImpl {

    public SmallParkingSpotImpl(Integer spotId) {
        this.spotId = spotId;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }


}
