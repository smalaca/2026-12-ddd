package com.smalaca.trainingcenter.opentrainings.application.trainingoffer;

import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.*;

import java.util.UUID;

public class TrainingOfferApplicationService {
    private final TrainingOfferRepository trainingOfferRepository;

    public TrainingOfferApplicationService(TrainingOfferRepository trainingOfferRepository) {
        this.trainingOfferRepository = trainingOfferRepository;
    }

    public void addTrainingOffer(AddTrainingOfferCommand command) {
        // tłumaczenie 0..*
        TrainingDefinitionId trainingDefinitionId = new TrainingDefinitionId(command.trainingDefinitionId());
        Price price = new Price(command.price());
        Period period = new Period(command.startDate(), command.endDate());

        // delegacje do domeny = 1
        TrainingOffer trainingOffer = new TrainingOffer(trainingDefinitionId, price, period);

        // zapis 1..* - zapis może oznaczać bazę danych, ale również opublikowanie zdarzenia
        trainingOfferRepository.save(trainingOffer);
    }

    public void changeDate(UUID id) {
        TrainingOffer trainingOffer = trainingOfferRepository.findById(id);

        trainingOffer.changeDate();

        trainingOfferRepository.save(trainingOffer);
    }

    public void confirmTraining(UUID id) {
        TrainingOffer trainingOffer = trainingOfferRepository.findById(id);

        trainingOffer.confirm();

        trainingOfferRepository.save(trainingOffer);
    }
}
