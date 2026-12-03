package com.cubefied.game.services.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus (code = HttpStatus.CONFLICT)
public class UniqueAttributeConflictException extends RuntimeException {
    public UniqueAttributeConflictException(String message) {
        super(message);
    }
}
