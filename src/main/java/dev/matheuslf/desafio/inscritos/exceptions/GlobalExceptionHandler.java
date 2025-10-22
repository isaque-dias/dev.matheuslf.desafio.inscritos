package dev.matheuslf.desafio.inscritos.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler(InvalidProjectDateException.class)
    public ResponseEntity<String> invalidProjectDateHandler(InvalidProjectDateException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("The end date must be after the start date!");
    }

    @ExceptionHandler(InvalidStatusException.class)
    public ResponseEntity<String> invalidStatusHandler(InvalidStatusException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Status!");
    }

    @ExceptionHandler(ProjectNameAlreadyExistsException.class)
    public ResponseEntity<String> projectNameAlreadyExistsHandler(ProjectNameAlreadyExistsException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body("This project name already exists!");
    }

    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<String> projectNotFoundHandler(ProjectNotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Project not found!");
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<String> taskNotFoundHandler(TaskNotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found!");
    }

}
