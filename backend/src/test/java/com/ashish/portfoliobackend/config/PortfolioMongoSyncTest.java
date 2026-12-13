package com.ashish.portfoliobackend.config;

import com.ashish.portfoliobackend.dto.CredentialDto;
import com.ashish.portfoliobackend.dto.ExperienceDto;
import com.ashish.portfoliobackend.dto.ProjectDto;
import com.ashish.portfoliobackend.entity.CredentialType;
import com.ashish.portfoliobackend.service.CredentialService;
import com.ashish.portfoliobackend.service.ExperienceService;
import com.ashish.portfoliobackend.service.ProjectService;
import org.bson.Document;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class PortfolioMongoSyncTest {

    private MongoTemplate mongoTemplate;
    private ProjectService projectService;
    private ExperienceService experienceService;
    private CredentialService credentialService;
    private PortfolioMongoSync sync;

    @BeforeEach
    void setUp() {
        mongoTemplate = mock(MongoTemplate.class);
        projectService = mock(ProjectService.class);
        experienceService = mock(ExperienceService.class);
        credentialService = mock(CredentialService.class);
        sync = new PortfolioMongoSync(mongoTemplate, projectService, experienceService, credentialService);
    }

    @Test
    void shouldSkipSyncWhenMarkerAlreadyExists() {
        when(mongoTemplate.exists(any(Query.class), eq("portfolio_migrations"))).thenReturn(true);

        sync.run(new DefaultApplicationArguments());

        verifyNoInteractions(projectService, experienceService, credentialService);
    }

    @Test
    void shouldSyncPortfolioRecordsOnceAndSaveMarker() {
        when(mongoTemplate.exists(any(Query.class), eq("portfolio_migrations"))).thenReturn(false);
        when(projectService.getAll()).thenReturn(List.of());
        when(experienceService.getAll()).thenReturn(List.of());
        when(credentialService.getAll()).thenReturn(List.of());

        sync.run(new DefaultApplicationArguments());

        verify(projectService, times(7)).create(any(ProjectDto.class));
        verify(experienceService, times(4)).create(argThat(exp ->
                !exp.getCompany().equals("Amaanitvam Foundation")
                        || "Full-Stack Developer Intern".equals(exp.getPosition())
        ));
        verify(credentialService, times(2)).create(argThat(c -> c.getType() == CredentialType.PUBLICATION));
        verify(mongoTemplate).save(any(Document.class), eq("portfolio_migrations"));
    }
}
