package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.persistency.idea;

import com.smalaca.trainingcenter.trainingcatalogue.domain.idea.Idea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
interface IdeaSpringDataRepository extends JpaRepository<Idea, UUID> {
}
