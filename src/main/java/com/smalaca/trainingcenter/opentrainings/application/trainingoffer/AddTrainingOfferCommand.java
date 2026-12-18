package com.smalaca.trainingcenter.opentrainings.application.trainingoffer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record AddTrainingOfferCommand(
        UUID trainingDefinitionId, BigDecimal price, LocalDate startDate, LocalDate endDate) {
}
