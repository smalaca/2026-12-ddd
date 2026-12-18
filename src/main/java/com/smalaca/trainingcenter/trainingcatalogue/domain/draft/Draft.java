package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.TrainerId;

// aggregate root
public class Draft {
    private final DraftCode draftCode;
    private final TrainerId trainerId;
    private final String title;
    private final String content;

    private Draft(DraftCode draftCode, TrainerId trainerId, String title, String content) {
        this.draftCode = draftCode;
        this.trainerId = trainerId;
        this.title = title;
        this.content = content;
    }

    // factory
    public static Draft create(String title, String content, TrainerId trainerId) {
        DraftCode draftCode = DraftCode.from(trainerId);
        return new Draft(draftCode, trainerId, title, content);
    }
}
