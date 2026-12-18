package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

// repository
public interface DraftRepository {
    void save(Draft draft);

    Draft findById(DraftId draftId);
}
