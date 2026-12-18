package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.api.rest.idea;

import com.smalaca.trainingcenter.trainingcatalogue.application.idea.IdeaApplicationService;
import com.smalaca.trainingcenter.trainingcatalogue.query.idea.IdeaReadModel;
import com.smalaca.trainingcenter.trainingcatalogue.query.idea.QueryService;
import org.springframework.web.bind.annotation.*;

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
    public UUID registerIdea(@RequestBody RegisterIdeaRequest request) {
        return applicationService.registerIdea(
                request.title(), request.content(), userIdFromSession());
    }

    private UUID userIdFromSession() {
        return null;
    }

    @GetMapping("{$id}")
    public IdeaReadModel getIdea(@PathVariable UUID id) {
        return queryService.getIdeaById(id);
    }
}
