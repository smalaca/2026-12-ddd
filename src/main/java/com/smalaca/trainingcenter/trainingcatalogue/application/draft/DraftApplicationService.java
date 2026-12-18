package com.smalaca.trainingcenter.trainingcatalogue.application.draft;

import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.Draft;
import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.DraftId;
import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.DraftRepository;
import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.TrainingDays;

import java.util.UUID;

public class DraftApplicationService {
    private final DraftRepository draftRepository;

    public DraftApplicationService(DraftRepository draftRepository) {
        this.draftRepository = draftRepository;
    }

    public void prepare(UUID draftId, int days) {
        DraftId draftIdVO = new DraftId(draftId);
        Draft draft = draftRepository.findById(draftIdVO);
        TrainingDays trainingDays = TrainingDays.of(days);

        draft.prepare(trainingDays);

        draftRepository.save(draft);
    }
}
