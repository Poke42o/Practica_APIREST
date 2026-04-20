package com.todo.entity.enums;

import java.util.Locale;

public enum TaskType {
    BUG(1, 3, 1),
    FEATURE(1, 13, null),
    IMPROVEMENT(1, 5, null);

    private final int minDuration;
    private final int maxDuration;
    private final Integer defaultDuration;

    TaskType(int minDuration, int maxDuration, Integer defaultDuration) {
        this.minDuration = minDuration;
        this.maxDuration = maxDuration;
        this.defaultDuration = defaultDuration;
    }

    public Integer normalizeDuration(Integer duration) {
        if (this == BUG && (duration == null || duration == 0)) {
            return defaultDuration;
        }
        return duration;
    }

    public void validateDuration(Integer duration) {
        if (duration == null) {
            throw new IllegalArgumentException("Duration is required for task type: " + this);
        }
        if (duration < minDuration || duration > maxDuration) {
            throw new IllegalArgumentException(this + " duration must be between " + minDuration + " and " + maxDuration);
        }
    }

    public static TaskType from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Task type must not be null");
        }
        return TaskType.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}
