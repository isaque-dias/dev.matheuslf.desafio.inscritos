package dev.matheuslf.desafio.inscritos.services;

import dev.matheuslf.desafio.inscritos.dto.request.ProjectRequest;
import dev.matheuslf.desafio.inscritos.exceptions.InvalidProjectDateException;
import dev.matheuslf.desafio.inscritos.exceptions.ProjectNameAlreadyExistsException;
import dev.matheuslf.desafio.inscritos.model.Project;
import dev.matheuslf.desafio.inscritos.repositories.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Deve registrar um projeto")
    void mustRegisterProject() {
        ProjectRequest request = new ProjectRequest(
                "My Project",
                "Description",
                LocalDate.now(),
                LocalDate.now().plusDays(10)
        );

        when(projectRepository.existsByName(request.name())).thenReturn(false);

        var response = projectService.registerProject(request);

        assertNotNull(response);
        assertEquals("My Project", response.name());
    }

    @Test
    @DisplayName("Deve lançar exceção quando o nome do Projeto já existir")
    void shouldThrowExceptionWhenProjectNameAlreadyExists(){
        var request = new ProjectRequest(
                "Existing",
                "Description",
                LocalDate.now(),
                LocalDate.now().plusDays(10)
        );

        when(projectRepository.existsByName("Existing")).thenReturn(true);

        assertThrows(ProjectNameAlreadyExistsException.class, () ->
                projectService.registerProject(request)
        );
    }

    @Test
    @DisplayName("Deve lançar uma exceção quando a data final for antes da data de início")
    void shouldThrowAnExceptionWhenTheEndDateIsBeforeTheStartDate(){
        var request = new ProjectRequest(
                "Invalid Date",
                "Description",
                LocalDate.now(),
                LocalDate.now().minusDays(1)
        );

        when(projectRepository.existsByName("Invalid Date")).thenReturn(false);

        assertThrows(InvalidProjectDateException.class, () ->
                projectService.registerProject(request)
        );
    }

    @Test
    @DisplayName("Deve mostrar todos os projetos cadastrados")
    void mustShowAllRegisteredProjects() {
        var project1 = Project.builder()
                .id(1L)
                .name("Project 01")
                .description("Description")
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(10))
                .tasks(new HashSet<>())
                .build();

        var project2 = Project.builder()
                .id(1L)
                .name("Project 02")
                .description("Description")
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(10))
                .tasks(new HashSet<>())
                .build();

        when(projectRepository.findAll()).thenReturn(List.of(project1, project2));

        var result = projectService.getAllProjects();

        assertEquals(2, result.size());

        assertTrue(result.stream().anyMatch(p -> p.name().equals("Project 01")));
        assertTrue(result.stream().anyMatch(p -> p.name().equals("Project 02")));

    }
}