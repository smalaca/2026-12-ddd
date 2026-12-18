package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import java.util.UUID;

// value object
public class IdeaId {
    private UUID id;

    public IdeaId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}
