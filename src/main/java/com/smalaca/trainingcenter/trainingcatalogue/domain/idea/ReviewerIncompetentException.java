package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

class ReviewerIncompetentException extends RuntimeException {
    ReviewerIncompetentException(ReviewerId reviewerId, IdeaId ideaId) {
        super("Reviewer with id " + reviewerId + " is incompetent to review idea with id " + ideaId);
    }
}
