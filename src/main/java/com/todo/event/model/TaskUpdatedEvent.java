package com.todo.event.model;

import com.todo.entity.Task;
import lombok.Getter;

@Getter
public class TaskUpdatedEvent {
    private final Task task;

    public TaskUpdatedEvent(Task task) {
        this.task = task;
    }
}