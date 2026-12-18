package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

// repository
public interface TrainingOfferRepository {
    void save(TrainingOffer trainingOffer);

    TrainingOffer findById(TrainingOfferId id);
}
