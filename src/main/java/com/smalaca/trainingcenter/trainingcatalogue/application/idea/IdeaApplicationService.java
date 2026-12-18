package com.smalaca.trainingcenter.trainingcatalogue.application.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.Idea;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public class IdeaApplicationService {
    private final IdeaRepository ideaRepository;

    public IdeaApplicationService(IdeaRepository ideaRepository) {
        this.ideaRepository = ideaRepository;
    }

    @Transactional
    public UUID registerIdea() {
        // tłumaczenie 0..*

        // delegacje do domeny = 1
        Idea idea = new Idea();

        // zapis 1..* - zapis może oznaczać bazę danych, ale również opublikowanie zdarzenia
        return ideaRepository.save(idea);
    }
}
