package com.todo.service;

import com.todo.dto.CreateTaskDto;
import com.todo.dto.TaskDto;
import com.todo.entity.Task;
import com.todo.entity.User;
import com.todo.entity.enums.TaskStatus;
import com.todo.entity.enums.TaskType;
import com.todo.event.model.TaskCreatedEvent;
import com.todo.event.model.TaskUpdatedEvent;
import com.todo.exception.BusinessRuleException;
import com.todo.exception.NoDataFoundException;
import com.todo.repository.TaskRepository;
import com.todo.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository; 
    private final ModelMapper modelMapper;
    private final TaskValidationService<CreateTaskDto> createTaskValidationService;
    private final ApplicationEventPublisher eventPublisher;

    public List<TaskDto> getAll() {
        return taskRepository.findAll()
                .stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    public TaskDto getById(int id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NoDataFoundException("The task does not exist with id: " + id));
        return modelMapper.map(task, TaskDto.class);
    }

    public TaskDto createTask(CreateTaskDto createTaskDto) {
        // 1. Validar Usuario existente
        User user = userRepository.findById(createTaskDto.getAssigneeId())
                .orElseThrow(() -> new NoDataFoundException("User not found with ID: " + createTaskDto.getAssigneeId()));

                createTaskValidationService.validate(createTaskDto);

        // 3. Mapeo y preparación de entidad
        Task task = modelMapper.map(createTaskDto, Task.class);
        task.setAssignee(user);
        task.setType(TaskType.from(createTaskDto.getType()));

        // REGLA: La tarea siempre inicia en TO_DO
        task.setStatus(TaskStatus.TO_DO);

        // REGLA: Validar rangos de duración por tipo y default para BUG
        validateAndSetDuration(task, createTaskDto.getDuration());
        
        Task saved = taskRepository.save(task);

        // PATRÓN OBSERVER: Notificar creación
        eventPublisher.publishEvent(new TaskCreatedEvent(saved));

        return modelMapper.map(saved, TaskDto.class);
    }

    public TaskDto updateTask(int id, CreateTaskDto taskInfo) {
        // 1. Validar existencia de Tarea y Usuario
        Task savedTask = taskRepository.findById(id)
                .orElseThrow(() -> new NoDataFoundException("The task does not exist with id: " + id));

        User user = userRepository.findById(taskInfo.getAssigneeId())
                .orElseThrow(() -> new NoDataFoundException("User not found with ID: " + taskInfo.getAssigneeId()));

        // 2. REGLA: Usuario activo
        if (user.getStatus() != User.UserStatus.ACTIVE) {
            throw new BusinessRuleException("Cannot assign task: User is INACTIVE");
        }

        TaskStatus newStatus = TaskStatus.from(taskInfo.getStatus());

        // 3. REGLA: Transición a DONE solo desde REVIEW /validacion que verifique
        if (!savedTask.getStatus().canTransitionTo(newStatus)) {
            throw new BusinessRuleException("Invalid transition: Task must be in REVIEW before moving to DONE");
        }

        // 4. REGLA: Validar duración si pasa a IN_PROGRESS/validacion que verifique
        if (newStatus == TaskStatus.IN_PROGRESS) {
            Integer finalDuration = (taskInfo.getDuration() != null) ? taskInfo.getDuration() : savedTask.getDuration();
            if (finalDuration == null || finalDuration <= 0) {
                throw new BusinessRuleException("Duration is required to set task as IN PROGRESS");
            }
        }

        // 5. REGLA: Validar rangos de duración según tipo de tarea
        savedTask.setType(TaskType.from(taskInfo.getType())); // Actualizamos tipo para validar
        validateAndSetDuration(savedTask, taskInfo.getDuration());

        // 6. Actualizar campos restantes/ Usar mapper
        modelMapper.map(taskInfo, savedTask);
        savedTask.setStatus(newStatus);
        savedTask.setAssignee(user);
        
        Task updated = taskRepository.save(savedTask);

        // PATRÓN OBSERVER: Notificar actualización
        eventPublisher.publishEvent(new TaskUpdatedEvent(updated));

        return modelMapper.map(updated, TaskDto.class);
    }

    public boolean deleteTask(int id) {
        if (!taskRepository.existsById(id)) {
            throw new NoDataFoundException("The task does not exist with id: " + id + " to delete");
        }
        taskRepository.deleteById(id);
        return true;
    }

    /**
     * Centraliza la lógica de validación de duración por tipo de tarea.
     */
    private void validateAndSetDuration(Task task, Integer duration) {
        TaskType type = task.getType();
        Integer normalizedDuration = type.normalizeDuration(duration);

        try {
            type.validateDuration(normalizedDuration);
        } catch (IllegalArgumentException ex) {
            throw new BusinessRuleException(ex.getMessage());
        }

        task.setDuration(normalizedDuration);
    }

    public TaskDto saveTaskDto(CreateTaskDto data) {
        return createTask(data);
    }
}