package com.todo.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.todo.dto.CreateTaskDto;
import com.todo.repository.UserRepository;
import com.todo.service.validation.ValidateUserActive;
import com.todo.service.validation.ValidateUserExist;
import com.todo.service.validation.ValidationRule;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CreateTaskValidationService implements TaskValidationService <CreateTaskDto> {

    private List <ValidationRule<CreateTaskDto>>  validations;
    private final UserRepository userRepository;
    
    @PostConstruct
    private void initialize(){
        validations.add(new ValidateTaskExist());
        validations.add(new ValidateUserExist(userRepository));
        validations.add(new ValidateUserActive(userRepository));
        
    }


    @Override
    public void validate(CreateTaskDto request) {
        validations.forEach(validation -> validation.validate(request));
    }
    
}
