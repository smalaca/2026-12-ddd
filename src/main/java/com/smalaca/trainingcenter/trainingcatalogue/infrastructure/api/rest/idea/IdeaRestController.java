package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.api.rest.idea;

import com.smalaca.trainingcenter.trainingcatalogue.application.idea.IdeaApplicationService;
import com.smalaca.trainingcenter.trainingcatalogue.query.idea.IdeaReadModel;
import com.smalaca.trainingcenter.trainingcatalogue.query.idea.QueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController("/idea")
public class IdeaRestController {
    private final IdeaApplicationService applicationService;
    private final QueryService queryService;

    public IdeaRestController(IdeaApplicationService applicationService, QueryService queryService) {
        this.applicationService = applicationService;
        this.queryService = queryService;
    }

    @PostMapping
    public UUID registerIdea() {
        return applicationService.registerIdea();
    }

    @GetMapping("{$id}")
    public IdeaReadModel getIdea(@PathVariable UUID id) {
        return queryService.getIdeaById(id);
    }
}
