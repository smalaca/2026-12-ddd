package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.draft.Draft;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

// aggregate root
@Entity
@Table(name = "ideas")
public class Idea {
    @Id
    private IdeaId id;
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
        return id.getId();
    }

    // factory
    public Draft accept() {
        isAccepted = true;
        return Draft.create(title, content, trainerId);
    }
}
