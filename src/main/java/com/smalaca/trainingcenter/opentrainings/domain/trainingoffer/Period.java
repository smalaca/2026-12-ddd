package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// value object
public class Period {
    private final LocalDate startDate;
    private final LocalDate endDate;

    private Period(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static Period from(LocalDate startDate, LocalDate endDate) {
        if (!endDate.isAfter(startDate)) {
            throw PeriodException.startAfterEnd(startDate, endDate);
        }

        if (startDate.isBefore(LocalDate.now().plusMonths(1))) {
            throw PeriodException.startTooEarly(startDate);
        }

        return new Period(startDate, endDate);
    }

    public boolean daysNotEqualTo(int days) {
        return ChronoUnit.DAYS.between(startDate, endDate) != days;
    }
}
