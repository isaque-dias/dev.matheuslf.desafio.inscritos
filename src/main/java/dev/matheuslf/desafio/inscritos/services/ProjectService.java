package dev.matheuslf.desafio.inscritos.services;

import dev.matheuslf.desafio.inscritos.dto.request.ProjectRequest;
import dev.matheuslf.desafio.inscritos.dto.response.ProjectResponse;
import dev.matheuslf.desafio.inscritos.dto.response.TaskResponse;
import dev.matheuslf.desafio.inscritos.exceptions.InvalidProjectDateException;
import dev.matheuslf.desafio.inscritos.exceptions.ProjectNameAlreadyExistsException;
import dev.matheuslf.desafio.inscritos.model.Project;
import dev.matheuslf.desafio.inscritos.model.Task;
import dev.matheuslf.desafio.inscritos.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }


    @Transactional
    public ProjectResponse registerProject (ProjectRequest request){
        if(projectRepository.existsByName(request.name())){
            throw new ProjectNameAlreadyExistsException("This project name already exists!");
        }

        if(request.endDate().isBefore(request.startDate()) || request.endDate().isEqual(request.startDate())){
            throw new InvalidProjectDateException("The end date must be after the start date!");
        }

        Project project = toEntity(request);
        projectRepository.save(project);

        return toResponse(project);
    }


    @Transactional(readOnly = true)
    public Set<ProjectResponse> getAllProjects(){
        List<Project> projects = projectRepository.findAll();

        return projects.stream().map(project -> new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getStartDate(),
                project.getEndDate(),
                project.getTasks().stream().map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getPriority(),
                        task.getDueDate(),
                        task.getProject().getId()
                )).collect(Collectors.toSet())
        )).collect(Collectors.toSet());
    }


    private Project toEntity(ProjectRequest request){
        return Project.builder()
                .name(request.name())
                .description(request.description())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .tasks(new HashSet<>())
                .build();
    }

    private ProjectResponse toResponse(Project project){
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getStartDate(),
                project.getEndDate(),
                project.getTasks().stream().map(this::taskToResponse).collect(Collectors.toSet())
        );
    }


    private TaskResponse taskToResponse(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getProject().getId()
        );
    }
}
