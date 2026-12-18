package com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer;

import java.time.LocalDate;
import java.util.UUID;

// value object
class PurchaseOfferCode {
    private final String code;

    private PurchaseOfferCode(String code) {
        this.code = code;
    }

    // factory
    static PurchaseOfferCode create(LocalDate registrationDate) {
        String value = "Offer/" +
                registrationDate.getYear() + "/" +
                registrationDate.getMonthValue() + "/" +
                UUID.randomUUID();
        return new PurchaseOfferCode(value);
    }
}
