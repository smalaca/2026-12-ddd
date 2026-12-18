package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.math.BigDecimal;

// value object
public class Price {
    private final BigDecimal price;

    public Price(BigDecimal price) {
        this.price = price;
    }
}
