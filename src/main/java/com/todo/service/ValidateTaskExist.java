package com.todo.service;

import com.todo.dto.CreateTaskDto;
import com.todo.exception.NoDataFoundException;
import com.todo.service.validation.ValidationRule;

public class ValidateTaskExist implements ValidationRule <CreateTaskDto> {

    @Override
    public void validate(CreateTaskDto request) {

           if (request.getAssigneeId() == null) {
            return;
        }
        if ( request.findById()){
              throw new NoDataFoundException("The task does not exist with id: " + id);
        }

    }
    
}
