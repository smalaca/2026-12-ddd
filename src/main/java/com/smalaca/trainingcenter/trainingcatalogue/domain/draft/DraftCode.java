package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;

import java.util.UUID;

// value object
class DraftCode {
    private final String value;

    private DraftCode(String value) {
        this.value = value;
    }

    // factory
    static DraftCode from(TrainerId trainerId) {
        return new DraftCode("DRAFT/" + trainerId.trainerId() + "/" + UUID.randomUUID()) ;
    }
}
