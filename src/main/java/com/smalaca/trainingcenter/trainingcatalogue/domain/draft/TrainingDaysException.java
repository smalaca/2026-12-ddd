package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

class TrainingDaysException extends RuntimeException {
    TrainingDaysException(int days) {
        super("Training days must be between 0 and 6 and was: " + days);
    }
}
