package com.todo.service.validation;

public interface ValidationRule <T> {

    void validate (T request);

    
    
}
