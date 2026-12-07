package com.joao.helpdesk.services.exceptions;

import java.util.ArrayList;
import java.util.List;

public class ValidationError extends StanderError {
    private static final long serialVersionUID = 1L;

    private List<FieldMessage> FielMessagesErros = new ArrayList<>();

    public ValidationError() {
        super();
    }

    public ValidationError(Long timestamp, Integer status, String error, String message, String path) {
        super(timestamp, status, error, message, path);
    }

    public List<FieldMessage> getFielMessagesErros() {
        return FielMessagesErros;
    }

    public void addErros(String field, String message) {
        this.FielMessagesErros.add(new FieldMessage(field, message));
    }
}
