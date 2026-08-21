package com.template.validator;

public interface Validador<T> {
    void validar(T objeto) throws IllegalArgumentException;
}
