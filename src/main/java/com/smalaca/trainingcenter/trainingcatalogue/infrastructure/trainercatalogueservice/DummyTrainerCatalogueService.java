package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.trainercatalogueservice;

import com.smalaca.trainingcenter.trainingcatalogue.domain.trainercatalogueservice.TrainerCatalogueService;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainercatalogueservice.TrainerCompencies;

public class DummyTrainerCatalogueService implements TrainerCatalogueService {
    @Override
    public boolean isIncompetent(TrainerCompencies trainerCompencies) {
        return false;
    }
}
