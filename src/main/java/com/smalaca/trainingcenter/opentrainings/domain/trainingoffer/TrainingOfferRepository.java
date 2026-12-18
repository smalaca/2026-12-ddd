package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.util.UUID;

// repository
public interface TrainingOfferRepository {
    void save(TrainingOffer trainingOffer);

    TrainingOffer findById(UUID id);
}
