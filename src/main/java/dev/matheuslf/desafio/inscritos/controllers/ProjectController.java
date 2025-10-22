package dev.matheuslf.desafio.inscritos.controllers;

import dev.matheuslf.desafio.inscritos.services.ProjectService;
import dev.matheuslf.desafio.inscritos.dto.request.ProjectRequest;
import dev.matheuslf.desafio.inscritos.dto.response.ProjectResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }


    @PostMapping("/projects")
    public ResponseEntity<ProjectResponse> saveProject(@RequestBody @Valid ProjectRequest request){
        ProjectResponse response = projectService.registerProject(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/projects")
    public ResponseEntity<Set<ProjectResponse>> getAllProjects(){
        Set<ProjectResponse> response = projectService.getAllProjects();
        return ResponseEntity.ok(response);
    }
}
