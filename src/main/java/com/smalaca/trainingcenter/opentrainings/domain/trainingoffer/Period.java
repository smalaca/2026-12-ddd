package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

import java.time.LocalDate;

// value object
public class Period {
    private final LocalDate startDate;
    private final LocalDate endDate;

    public Period(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
