package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.Draft;
import com.smalaca.trainingcenter.trainingcatalogue.domain.trainerid.TrainerId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

// aggregate root
@Entity
@Table(name = "ideas")
public class Idea {
    @Id
    private IdeaId ideaId;
    private IdeaCode ideaCode;
    private String title;
    private String content;
    private TrainerId trainerId;
    private boolean isAccepted;

    public Idea(IdeaCode ideaCode, String title, String content, TrainerId trainerId) {
        this.ideaCode = ideaCode;
        this.title = title;
        this.content = content;
        this.trainerId = trainerId;
    }

    public UUID getId() {
        return ideaId.getId();
    }

    // factory
    public Draft accept() {
        isAccepted = true;
        return Draft.create(ideaId, title, content, trainerId);
    }
}
