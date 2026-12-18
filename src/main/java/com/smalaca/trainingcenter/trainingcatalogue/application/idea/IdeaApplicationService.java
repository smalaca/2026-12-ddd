package com.smalaca.trainingcenter.trainingcatalogue.application.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.Draft;
import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.DraftRepository;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.*;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainercatalogueservice.TrainerCatalogueService;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public class IdeaApplicationService {
    private final IdeaRepository ideaRepository;
    private final DraftRepository draftRepository;
    private final TrainerCatalogueService trainerCatalogueService;

    public IdeaApplicationService(IdeaRepository ideaRepository, DraftRepository draftRepository, TrainerCatalogueService trainerCatalogueService) {
        this.ideaRepository = ideaRepository;
        this.draftRepository = draftRepository;
        this.trainerCatalogueService = trainerCatalogueService;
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

    public void accept(UUID ideaId, UUID reviewerId) {
        // tłumaczenie 0..*
        IdeaId ideaIdVO = new IdeaId(ideaId);
        ReviewerId reviewerIdVO = new ReviewerId(reviewerId);
        Idea idea = ideaRepository.findById(ideaIdVO);

        // delegacje do domeny = 1
        Draft draft = idea.accept(reviewerIdVO, trainerCatalogueService);
//        Draft draft = new Draft(idea.getTitle(), idea.getContent()); NIE - bo narusza enkapsulację

        // zapis 1..*
        ideaRepository.save(idea);
        draftRepository.save(draft);
    }
}
