package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.persistency.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.Idea;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaRepository;

import java.util.UUID;

public class JpaIdeaRepository implements IdeaRepository {
    private final IdeaSpringDataRepository ideaSpringDataRepository;

    public JpaIdeaRepository(IdeaSpringDataRepository ideaSpringDataRepository) {
        this.ideaSpringDataRepository = ideaSpringDataRepository;
    }

    @Override
    public UUID save(Idea idea) {
        Idea saved = ideaSpringDataRepository.save(idea);
        return saved.getId();
    }
}
