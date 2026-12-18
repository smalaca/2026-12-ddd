package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import java.util.UUID;

// repository
public interface IdeaRepository {
    UUID save(Idea idea);

    Idea findById(IdeaId ideaId);
}
