package com.smalaca.trainingcenter.opentrainings.domain.trainingcatalogueservice;

import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.TrainingDefinitionId;

public interface TrainingCatalogueService {
    TrainingDefinitionResponse findTrainingDefinition(TrainingDefinitionId trainingDefinitionId);
}
