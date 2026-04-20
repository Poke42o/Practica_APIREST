package com.todo.service.validation;

import org.springframework.stereotype.Component;

import com.todo.dto.CreateTaskDto;
import com.todo.entity.enums.TaskStatus;
import com.todo.exception.BusinessRuleException;
import com.todo.exception.NoDataFoundException;
import com.todo.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class VerifyStatusTransition implements ValidationRule<CreateTaskDto> {

    
    private final TaskRepository taskRepository;

    @Override
    public void validate(CreateTaskDto request) {
 Task task = taskRepository.findById(request.getId())
                .orElseThrow(() -> new NoDataFoundException("The task does not exist with id: " + request.getId()));

        TaskStatus requestedStatus = TaskStatus.from(request.getStatus());
        if (requestedStatus == TaskStatus.DONE && task.getStatus() != TaskStatus.REVIEW) {
            throw new BusinessRuleException("Invalid transition: Task must be in REVIEW before moving to DONE");
        }
    }

}
