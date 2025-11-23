package org.lld.parking.lot.fare;


import org.lld.parking.lot.ticket.Ticket;
import org.lld.parking.lot.utils.VehicleSize;
import org.lld.parking.lot.vehicle.Vehicle;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class FareStrategyImpl implements FareStrategy{

    Map<VehicleSize, BigDecimal> vehicleSizeFareMap;

    public FareStrategyImpl() {
        vehicleSizeFareMap = new HashMap<>();
        vehicleSizeFareMap.put(VehicleSize.SMALL, BigDecimal.valueOf(5));
        vehicleSizeFareMap.put(VehicleSize.MEDIUM, BigDecimal.valueOf(7));
        vehicleSizeFareMap.put(VehicleSize.LARGE, BigDecimal.valueOf(10));
    }

    @Override
    public Fare calculateFare(Vehicle vehicle) {
        Ticket ticket = vehicle.getTicket();
        ticket.setExitTime(LocalDateTime.now());
        Duration duration = ticket.getDuration();

        return switch (vehicle.getSize()) {
            case SMALL ->
                    new BaseFareImpl(vehicleSizeFareMap.get(VehicleSize.SMALL).multiply(BigDecimal.valueOf(duration.toHours())));
            case MEDIUM ->
                    new BaseFareImpl(vehicleSizeFareMap.get(VehicleSize.MEDIUM).multiply(BigDecimal.valueOf(duration.toHours())));
            case LARGE ->
                    new BaseFareImpl(vehicleSizeFareMap.get(VehicleSize.LARGE).multiply(BigDecimal.valueOf(duration.toHours())));
        };
    }
}
