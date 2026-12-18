package com.smalaca.trainingcenter.opentrainings.domain.trainingoffer;

// aggregate root
public class TrainingOffer {
    private TrainingOfferId trainingOfferId;
    private TrainingDefinitionId trainingDefinitionId;
    private Price price;
    private Period period;

    public TrainingOffer(TrainingDefinitionId trainingDefinitionId, Price price, Period period) {
        this.trainingDefinitionId = trainingDefinitionId;
        this.price = price;
        this.period = period;
    }

    public void changeDate() {

    }

    public void confirm() {

    }
}
