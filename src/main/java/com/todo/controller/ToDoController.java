package com.todo.controller;


import com.todo.dto.CreateTaskDto;
import com.todo.dto.TaskDto;
import com.todo.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tasks")
@RequiredArgsConstructor
public class ToDoController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskDto> addTask(@RequestBody @Valid CreateTaskDto data) {
        TaskDto responseApi = this.taskService.saveTaskDto(data);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseApi);
    }

    @GetMapping()
    public ResponseEntity<List<TaskDto>> getAll() {
        List<TaskDto> results = taskService.getAll();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> getById(@PathVariable("id") Integer id) {
        TaskDto task = taskService.getById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable("id") Integer id, @RequestBody @Valid CreateTaskDto request) {
        var result = taskService.updateTask(id, request);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable("id") Integer id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}

