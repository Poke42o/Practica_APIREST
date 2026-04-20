package com.todo.service.validation;

import com.todo.dto.CreateTaskDto;
import com.todo.exception.NoDataFoundException;
import com.todo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ValidateUserExist implements ValidationRule<CreateTaskDto> {

    private final UserRepository userRepository;

    @Override
    public void validate(CreateTaskDto request) {

        if (request.getAssigneeId() == null) {
            return;
        }

        if (!userRepository.existsById(request.getAssigneeId())) {
              throw new NoDataFoundException("User not found with ID: " + request.getAssigneeId());
        }
         
    }

}
