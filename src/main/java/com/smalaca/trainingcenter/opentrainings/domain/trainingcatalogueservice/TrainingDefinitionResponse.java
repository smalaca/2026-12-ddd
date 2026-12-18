package com.smalaca.trainingcenter.opentrainings.domain.trainingcatalogueservice;

import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.Price;
import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.TrainingDefinitionId;

public record TrainingDefinitionResponse(
        TrainingDefinitionId trainingDefinitionId, Price price, int days) {
}
