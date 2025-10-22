package dev.matheuslf.desafio.inscritos.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidProjectDateException extends RuntimeException {

    public InvalidProjectDateException(String message) {
        super(message);
    }
}
