package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;

import java.util.UUID;

// value object
public class IdeaCode {
    private final String value;

    private IdeaCode(String value) {
        this.value = value;
    }

    // factory
    public static IdeaCode from(TrainerId trainerId) {
        return new IdeaCode("IDEA/" + trainerId.trainerId() + UUID.randomUUID());
    }
}
