package com.smalaca.trainingcenter.opentrainings.application.trainingoffer;

import com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer.PurchaseOffer;
import com.smalaca.trainingcenter.opentrainings.domain.purchaseoffer.PurchaseOfferRepository;
import com.smalaca.trainingcenter.opentrainings.domain.trainingoffer.*;

import java.time.LocalDate;
import java.util.UUID;

public class TrainingOfferApplicationService {
    private final TrainingOfferRepository trainingOfferRepository;
    private final PurchaseOfferRepository purchaseOfferRepository;
    private final TrainingOfferFactory trainingOfferFactory;

    public TrainingOfferApplicationService(TrainingOfferRepository trainingOfferRepository, PurchaseOfferRepository purchaseOfferRepository, TrainingOfferFactory trainingOfferFactory) {
        this.trainingOfferRepository = trainingOfferRepository;
        this.purchaseOfferRepository = purchaseOfferRepository;
        this.trainingOfferFactory = trainingOfferFactory;
    }

    public void addTrainingOffer(AddTrainingOfferCommand command) {
        // tłumaczenie 0..*
        TrainingDefinitionId trainingDefinitionId = new TrainingDefinitionId(command.trainingDefinitionId());
        Price price = Price.from(command.price());
        Period period = Period.from(command.startDate(), command.endDate());

        // delegacje do domeny = 1
        TrainingOffer trainingOffer = trainingOfferFactory.create(trainingDefinitionId, price, period);

        // zapis 1..* - zapis może oznaczać bazę danych, ale również opublikowanie zdarzenia
        trainingOfferRepository.save(trainingOffer);
    }

    public void changeDate(UUID trainingOfferId) {
        TrainingOfferId trainingOfferIdVO = new TrainingOfferId(trainingOfferId);
        TrainingOffer trainingOffer = trainingOfferRepository.findById(trainingOfferIdVO);

        trainingOffer.changeDate();

        trainingOfferRepository.save(trainingOffer);
    }

    public void confirmTraining(UUID trainingOfferId) {
        TrainingOfferId trainingOfferIdVO = new TrainingOfferId(trainingOfferId);
        TrainingOffer trainingOffer = trainingOfferRepository.findById(trainingOfferIdVO);

        trainingOffer.confirm();

        trainingOfferRepository.save(trainingOffer);
    }

    public void registerParticipation(UUID trainingOfferId, LocalDate registrationDate) {
        TrainingOfferId trainingOfferIdVO = new TrainingOfferId(trainingOfferId);
        TrainingOffer trainingOffer = trainingOfferRepository.findById(trainingOfferIdVO);

        PurchaseOffer purchaseOffer = trainingOffer.registerParticipation(registrationDate);

        purchaseOfferRepository.save(purchaseOffer);
    }
}
