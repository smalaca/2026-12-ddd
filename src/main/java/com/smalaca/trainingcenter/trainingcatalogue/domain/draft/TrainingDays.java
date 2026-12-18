package com.smalaca.trainingcenter.trainingcatalogue.domain.draft;

// value object
public class TrainingDays {
    private final int days;

    private TrainingDays(int days) {
        this.days = days;
    }

    // factory
    public static TrainingDays of(int days) {
        if  (days < 0 || days > 6) {
            throw new TrainingDaysException(days);
        }
        return new TrainingDays(days);
    }
}
