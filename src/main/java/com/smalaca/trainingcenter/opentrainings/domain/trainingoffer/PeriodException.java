package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.time.LocalDate;

class PeriodException extends RuntimeException {
    private PeriodException(String message) {
        super(message);
    }

    static PeriodException startAfterEnd(LocalDate startDate, LocalDate endDate) {
        return new PeriodException("Start date: " + startDate + " must be after end date: " + endDate);
    }

    static PeriodException startTooEarly(LocalDate startDate) {
        return new PeriodException("Start date: " + startDate + ", must be at least one month in the future");
    }
}
