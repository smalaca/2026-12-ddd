package com.smalaca.trainingcenter.trainingcatalogue.query.idea;

import java.util.UUID;

public class QueryService {
    private final IdeaReadModelRepository ideaReadModelRepository;

    public QueryService(IdeaReadModelRepository ideaReadModelRepository) {
        this.ideaReadModelRepository = ideaReadModelRepository;
    }

    public IdeaReadModel getIdeaById(UUID id) {
        return ideaReadModelRepository.findById(id).orElseThrow();
    }
}
