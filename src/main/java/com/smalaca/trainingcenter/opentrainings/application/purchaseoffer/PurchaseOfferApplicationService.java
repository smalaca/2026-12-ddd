package com.smalaca.trainingcenter.opentrainings.application.purchaseoffer;

import com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer.PurchaseOffer;
import com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer.PurchaseOfferRepository;

public class PurchaseOfferApplicationService {
    private final PurchaseOfferRepository purchaseOfferRepository;

    public PurchaseOfferApplicationService(PurchaseOfferRepository purchaseOfferRepository) {
        this.purchaseOfferRepository = purchaseOfferRepository;
    }

    public void registerParticipation() {
        PurchaseOffer purchaseOffer = new PurchaseOffer();

        purchaseOfferRepository.save(purchaseOffer);
    }
}
