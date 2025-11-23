package org.lld.parking.lot.spot;


import org.lld.parking.lot.utils.VehicleSize;

public class ParkingSpotFactoryImpl implements ParkingSpotFactory{

    @Override
    public ParkingSpot createParkingSpot(VehicleSize vehicleSize, Integer spotId) {
        return switch (vehicleSize) {
            case SMALL -> new SmallParkingSpotImpl(spotId);
            case MEDIUM -> new MediumParkingSpotImpl(spotId);
            case LARGE -> new LargeParkingSpotImpl(spotId);
        };
    }
}
