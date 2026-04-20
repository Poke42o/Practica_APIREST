package com.todo.entity.enums;

import java.util.Locale;

public enum TaskStatus {
    TO_DO,
    IN_PROGRESS,
    REVIEW,
    DONE;

    public boolean canTransitionTo(TaskStatus next) {
        if (next == DONE) {
            return this == REVIEW;
        }
        return true;
    }

    public static TaskStatus from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Task status must not be null");
        }
        return TaskStatus.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}
