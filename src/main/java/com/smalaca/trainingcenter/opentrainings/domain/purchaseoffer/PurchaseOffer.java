package com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer;

import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.Price;
import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.TrainingOfferId;

import java.time.LocalDate;

// aggregate root
public class PurchaseOffer {
    private PurchaseOfferId purchaseOfferId;
    private TrainingOfferId trainingOfferId;
    private Price price;
    private LocalDate registrationDate;

    private PurchaseOffer(TrainingOfferId trainingOfferId, Price price, LocalDate registrationDate) {
        this.trainingOfferId = trainingOfferId;
        this.price = price;
        this.registrationDate = registrationDate;
    }

    // factory
    public static PurchaseOffer create(TrainingOfferId trainingOfferId, Price price, LocalDate registrationDate) {
        PurchaseOfferCode purchaseOfferCode = PurchaseOfferCode.create(registrationDate);
        return new PurchaseOffer(trainingOfferId, price, registrationDate);
    }
}
