package dev.matheuslf.desafio.inscritos.services;

import dev.matheuslf.desafio.inscritos.dto.request.TaskRequest;
import dev.matheuslf.desafio.inscritos.dto.response.TaskResponse;
import dev.matheuslf.desafio.inscritos.exceptions.InvalidStatusException;
import dev.matheuslf.desafio.inscritos.exceptions.ProjectNotFoundException;
import dev.matheuslf.desafio.inscritos.exceptions.TaskNotFoundException;
import dev.matheuslf.desafio.inscritos.model.Project;
import dev.matheuslf.desafio.inscritos.model.Task;
import dev.matheuslf.desafio.inscritos.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.model.enums.Status;
import dev.matheuslf.desafio.inscritos.repositories.ProjectRepository;
import dev.matheuslf.desafio.inscritos.repositories.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public TaskResponse registerTask(TaskRequest request){
        Project project = projectRepository.findById(request.projectId())
                .orElseThrow(() -> new ProjectNotFoundException("Project not found!"));

        Task task = toEntity(request);
        taskRepository.save(task);

        return toResponse(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasks(Status status, Priority priority, Long projectId){
        List<Task> tasks = taskRepository.findAll();

        return tasks.stream()
                .filter(task -> status == null || task.getStatus() == status)
                .filter(task -> priority == null || task.getPriority() == priority)
                .filter(task -> projectId == null || task.getProject().getId().equals(projectId))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskResponse updateTaskStatus(Long id, String status){
        System.out.println("TaskService: Atualizando task " + id + " para status: " + status);
        
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found!"));

        Status newStatus;

        try{
            newStatus = Status.valueOf(status.toUpperCase());
        }
        catch (IllegalArgumentException exception){
            throw new InvalidStatusException("Invalid Status: " + status);
        }

        System.out.println("TaskService: Status anterior: " + task.getStatus() + ", Novo status: " + newStatus);
        
        task.setStatus(newStatus);
        Task updated = taskRepository.save(task);

        System.out.println("TaskService: Task salva com sucesso. Status final: " + updated.getStatus());

        return toResponse(updated);
    }


    @Transactional
    public void deleteTask(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found!"));

        taskRepository.delete(task);
    }


    private Task toEntity(TaskRequest request){
        Project project = Project.builder()
                .id(request.projectId())
                .build();

        return Task.builder()
                .title(request.title())
                .description(request.description())
                .status(request.status())
                .priority(request.priority())
                .dueDate(request.dueDate())
                .project(project)
                .build();
    }

    private TaskResponse toResponse(Task task){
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
