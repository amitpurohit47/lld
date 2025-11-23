package org.lld.parking.lot.fare;


import org.lld.parking.lot.vehicle.Vehicle;

public interface FareStrategy {
    Fare calculateFare(Vehicle vehicle);
}
