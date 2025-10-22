package dev.matheuslf.desafio.inscritos.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ProjectNameAlreadyExistsException extends RuntimeException {

    public ProjectNameAlreadyExistsException(String message) {
        super(message);
    }
}
