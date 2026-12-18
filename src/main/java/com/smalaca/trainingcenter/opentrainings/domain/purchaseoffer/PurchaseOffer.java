package com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer;

import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.Price;
import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.TrainingOfferId;

// aggregate root
public class PurchaseOffer {
    private final TrainingOfferId trainingOfferId;
    private final Price price;

    public PurchaseOffer(TrainingOfferId trainingOfferId, Price price) {
        this.trainingOfferId = trainingOfferId;
        this.price = price;
    }
}
