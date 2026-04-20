package com.todo.event.handler;

import com.todo.event.model.TaskCreatedEvent;
import com.todo.event.model.TaskUpdatedEvent;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class TaskEventListener {

    @Async
    @EventListener
    public void handleTaskCreated(TaskCreatedEvent event) {
        var task = event.getTask();

        System.out.println("------ EVENTO RECIBIDO ------");
        System.out.println("Notificando al asignado: " + task.getAssignee().getName());
        System.out.println("Nueva tarea: " + task.getTitle() + " [Estado: " + task.getStatus() + "]");
        System.out.println("-----------------------------");
    }

    @EventListener
    public void handleTaskUpdated(TaskUpdatedEvent event) {
        System.out.println("LOG: Tarea actualizada ID " + event.getTask().getId() +
                " nuevo estado: " + event.getTask().getStatus());
    }
}