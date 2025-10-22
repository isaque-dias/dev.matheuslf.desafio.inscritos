package dev.matheuslf.desafio.inscritos.services;

import dev.matheuslf.desafio.inscritos.dto.request.TaskRequest;
import dev.matheuslf.desafio.inscritos.dto.response.TaskResponse;
import dev.matheuslf.desafio.inscritos.model.Project;
import dev.matheuslf.desafio.inscritos.model.Task;
import dev.matheuslf.desafio.inscritos.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.model.enums.Status;
import dev.matheuslf.desafio.inscritos.repositories.ProjectRepository;
import dev.matheuslf.desafio.inscritos.repositories.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }


    @Test
    @DisplayName("Deve registrar uma tarefa com sucesso")
    void mustRegisterTask() {
        TaskRequest request = new TaskRequest(
                "My Task",
                "Description",
                Status.DONE,
                Priority.MEDIUM,
                LocalDate.now(),
                1L
        );

        Project project = Project.builder().id(1L).name("My Project").build();

        Task savedTask = Task.builder()
                .id(1L)
                .title("My Task")
                .description("Description")
                .status(Status.DONE)
                .priority(Priority.MEDIUM)
                .dueDate(LocalDate.now())
                .project(project)
                .build();

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        TaskResponse response = taskService.registerTask(request);

        assertNotNull(response);
        assertEquals("My Task", response.title());
        assertEquals(Status.DONE, response.status());
        assertEquals(1L, response.projectId());
    }

    @Test
    @DisplayName("Deve retornar todas as tarefas")
    void mustReturnAllTasks() {
        Project project = Project.builder().id(1L).build();

        Task task1 = Task.builder()
                .id(1L)
                .title("Task 1")
                .status(Status.TODO)
                .priority(Priority.MEDIUM)
                .project(project)
                .build();

        Task task2 = Task.builder()
                .id(2L)
                .title("Task 2")
                .status(Status.DONE)
                .priority(Priority.HIGH)
                .project(project)
                .build();

        when(taskRepository.findAll()).thenReturn(List.of(task1, task2));

        List<TaskResponse> tasks = taskService.getTasks(null, null, null);

        assertEquals(2, tasks.size());
        assertEquals("Task 1", tasks.get(0).title());
    }

    @Test
    @DisplayName("Deve atualizar o status da tarefa")
    void mustUpdateTaskStatus() {
        Long taskId = 1L;
        Project project = Project.builder().id(1L).build();

        Task task = Task.builder()
                .id(taskId)
                .title("Old Task")
                .status(Status.TODO)
                .project(project)
                .build();

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskResponse response = taskService.updateTaskStatus(taskId, "DONE");

        assertEquals(Status.DONE, response.status());
        assertEquals(taskId, response.id());
    }

    @Test
    @DisplayName("Deve deletar a tarefa")
    void mustDeleteTask() {
        Long taskId = 1L;
        Task task = Task.builder().id(taskId).build();

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository, times(1)).delete(task);
    }
}