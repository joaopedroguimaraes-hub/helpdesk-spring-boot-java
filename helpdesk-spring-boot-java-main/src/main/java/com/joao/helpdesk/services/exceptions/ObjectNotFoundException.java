package com.joao.helpdesk.services.exceptions;

public class ObjectNotFoundException extends RuntimeException{
    private static final long serialVersionULD = 1L;

    public ObjectNotFoundException(String message) {
        super(message);
    }

    public ObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
