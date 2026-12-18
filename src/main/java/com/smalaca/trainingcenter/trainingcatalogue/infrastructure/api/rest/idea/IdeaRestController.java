package com.smalaca.trainingcenter.trainingcatalogue.infrastructure.api.rest.idea;

import com.smalaca.trainingcenter.trainingcatalogue.application.idea.IdeaApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController("/idea")
public class IdeaRestController {
    private final IdeaApplicationService applicationService;

    public IdeaRestController(IdeaApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public UUID registerIdea() {
        return applicationService.registerIdea();
    }
}
