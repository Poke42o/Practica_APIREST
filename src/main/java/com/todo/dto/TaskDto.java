package com.todo.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDto {

    private Integer id;

    @NotBlank(message = "the title field cannot be empty")
    @Size(max = 50, message = "the title field cannot exceed 50 characters")
    private String title;

    @NotBlank(message = "the description field cannot be empty")
    @Size(max = 500, message = "the description field cannot exceed 500 characters")
    private String description;

    @NotNull(message = "the status field cannot be null")
    private String status;

    @NotNull(message = "the type field cannot be null")
    private String type;

    @NotBlank(message = "the assignee field cannot be empty")
    @Size(max = 30, message = "the assignee field cannot exceed 30 characters")
    private String assignee;

    @NotNull(message = "the duration field cannot be null")
    @Positive(message = "the duration field must be positive")
    private Integer duration;
}
