package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.math.BigDecimal;

// value object
public class Price {
    private static final BigDecimal MINIMAL = new BigDecimal(1000);
    private static final BigDecimal MAXIMUM = new BigDecimal(20000);

    private final BigDecimal price;

    private Price(BigDecimal price) {
        this.price = price;
    }

    public static Price from(BigDecimal price) {
        if (price.compareTo(MINIMAL) < 0 || price.compareTo(MAXIMUM) > 0) {
            return new Price(price);
        }

        throw new PriceException(price);
    }

    Price times(int amount) {
        return new Price(price.multiply(BigDecimal.valueOf(amount)));
    }

    boolean isGreaterThan(Price price) {
        return this.price.compareTo(price.price) > 0;
    }
}
