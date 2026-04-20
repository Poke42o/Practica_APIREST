package com.todo.event.model;

import com.todo.entity.Task;
import lombok.Getter;

@Getter
public class TaskCreatedEvent {
    private final Task task;

    public TaskCreatedEvent(Task task) {
        this.task = task;
    }
}