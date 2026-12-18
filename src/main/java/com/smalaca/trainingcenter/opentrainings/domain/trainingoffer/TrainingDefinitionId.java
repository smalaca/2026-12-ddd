package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.util.UUID;

// value object
public class TrainingDefinitionId {
    private final UUID id;

    public TrainingDefinitionId(UUID id) {
        this.id = id;
    }
}
