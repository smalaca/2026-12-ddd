package com.smalaca.trainingcenter.trainingcatalogue.application.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.Idea;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaCode;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaRepository;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.TrainerId;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public class IdeaApplicationService {
    private final IdeaRepository ideaRepository;

    public IdeaApplicationService(IdeaRepository ideaRepository) {
        this.ideaRepository = ideaRepository;
    }

    @Transactional
    public UUID registerIdea(String title, String content, UUID trainerId) {
        // tłumaczenie 0..*
        TrainerId trainerIdVO = new TrainerId(trainerId);
        IdeaCode ideaCode = IdeaCode.from(trainerIdVO);

        // delegacje do domeny = 1
        Idea idea = new Idea(ideaCode, title, content, trainerIdVO);

        // zapis 1..* - zapis może oznaczać bazę danych, ale również opublikowanie zdarzenia
        return ideaRepository.save(idea);
    }
}
