package org.lld.parking.lot.fare;

import java.math.BigDecimal;

public class BaseFareImpl implements Fare{

    private BigDecimal fare;

    public BaseFareImpl(BigDecimal fare) {
        this.fare = fare;
    }

    @Override
    public BigDecimal getFare() {
        return fare;
    }

}
