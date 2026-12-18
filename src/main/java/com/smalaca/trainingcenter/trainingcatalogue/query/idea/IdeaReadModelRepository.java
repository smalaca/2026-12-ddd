package com.smalaca.trainingcenter.trainingcatalogue.query.idea;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IdeaReadModelRepository extends JpaRepository<IdeaReadModel, UUID> {
}
