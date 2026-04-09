package com.project.userTest.Exceptions;

public class DuplicateResourceException extends BusinessException {

    public DuplicateResourceException(String resource, String value) {
        super(String.format("%s já cadastrado com o valor: %s", resource, value));
    }
}