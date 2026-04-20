package com.todo.service.validation;

import com.todo.dto.CreateTaskDto;
import com.todo.entity.User.UserStatus;
import com.todo.exception.BusinessRuleException;
import com.todo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ValidateUserActive implements ValidationRule <CreateTaskDto> {
    
    private final UserRepository userRepository;

    @Override
    public void validate (CreateTaskDto request) {

        if (request == null || request.getAssigneeId() == null) {
            return;   
        }
        var user = userRepository.findById(request.getAssigneeId())
        .orElseThrow(() ->  new BusinessRuleException("User does not exist."));

        if (!UserStatus.ACTIVE.equals(user.getStatus())) {
            throw new BusinessRuleException("User is Inactive");
        }


    }
}
