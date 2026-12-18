package com.smalaca.trainingcenter.trainingcatalogue.application.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.Draft;
import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.DraftRepository;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.*;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public class IdeaApplicationService {
    private final IdeaRepository ideaRepository;
    private final DraftRepository draftRepository;

    public IdeaApplicationService(IdeaRepository ideaRepository, DraftRepository draftRepository) {
        this.ideaRepository = ideaRepository;
        this.draftRepository = draftRepository;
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

    public void accept(UUID ideaId) {
        // tłumaczenie 0..*
        IdeaId ideaIdVO = new IdeaId(ideaId);
        Idea idea = ideaRepository.findById(ideaIdVO);

        // delegacje do domeny = 1
        Draft draft = idea.accept();
//        Draft draft = new Draft(idea.getTitle(), idea.getContent()); NIE - bo narusza enkapsulację

        // zapis 1..*
        ideaRepository.save(idea);
        draftRepository.save(draft);
    }
}
