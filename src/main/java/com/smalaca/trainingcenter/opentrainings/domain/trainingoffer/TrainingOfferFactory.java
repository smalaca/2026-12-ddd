package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import com.smalaca.trainingcenter.opentrainings.domain.trainingcatalogueservice.TrainingCatalogueService;
import com.smalaca.trainingcenter.opentrainings.domain.trainingcatalogueservice.TrainingDefinitionResponse;

// factory
public class TrainingOfferFactory {
    private final TrainingCatalogueService trainingCatalogueService;

    public TrainingOfferFactory(TrainingCatalogueService trainingCatalogueService) {
        this.trainingCatalogueService = trainingCatalogueService;
    }

    public TrainingOffer create(TrainingDefinitionId trainingDefinitionId, Price price, Period period) {
        TrainingDefinitionResponse trainingDefinition = trainingCatalogueService.findTrainingDefinition(trainingDefinitionId);

        if (price.isGreaterThan(trainingDefinition.price().times(2))) {
            throw new IllegalArgumentException("Price is not acceptable");
        }

        if (period.daysNotEqualTo(trainingDefinition.days())) {
            throw new IllegalArgumentException("Days amount is incorrect");
        }

        return new TrainingOffer(trainingDefinitionId, price, period);
    }
}
