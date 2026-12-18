package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaId;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;

// aggregate root
public class Draft {
    private TrainingDays trainingDays;
    private DraftId draftId;
    private DraftCode draftCode;
    private IdeaId ideaId;
    private TrainerId trainerId;
    private String title;
    private String content;

    private Draft(DraftCode draftCode, IdeaId ideaId, TrainerId trainerId, String title, String content) {
        this.draftCode = draftCode;
        this.ideaId = ideaId;
        this.trainerId = trainerId;
        this.title = title;
        this.content = content;
    }

    // factory
    public static Draft create(IdeaId ideaId, String title, String content, TrainerId trainerId) {
        DraftCode draftCode = DraftCode.from(trainerId);
        return new Draft(draftCode, ideaId, trainerId, title, content);
    }

    public void prepare(TrainingDays trainingDays) {
        this.trainingDays = trainingDays;
    }
}
