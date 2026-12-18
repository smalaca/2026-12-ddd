package com.smalaca.trainingcenter.trainingcatalogue.domain.trainercatalogueservice;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.IdeaId;
import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.ReviewerId;

public record TrainerCompencies(ReviewerId reviewerId, IdeaId ideaId) {
}
