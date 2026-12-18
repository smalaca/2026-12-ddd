package com.smalaca.trainingcenter.trainingcatalogue.domain.idea;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.UUID;

// aggregate root
@Entity
@Table(name = "ideas")
public class Idea {
    public UUID getId() {
        return null;
    }
}
