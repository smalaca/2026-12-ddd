package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.math.BigDecimal;

class PriceException extends RuntimeException {
    PriceException(BigDecimal price) {
        super("Price " + price + " is not valid");
    }
}
