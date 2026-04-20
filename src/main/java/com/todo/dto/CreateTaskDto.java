package com.todo.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateTaskDto {

    private Integer id;

    @NotBlank(message = "the title field cannot be empty")
    @Size(max = 50, message = "the title field cannot exceed 50 characters")
    private String title;

    @NotBlank(message = "the description field cannot be empty")
    @Size(max = 500, message = "the description field cannot exceed 500 characters")
    private String description;

    @NotBlank(message = "the type field cannot be empty")
    private String type;

    @NotBlank(message = "the status field cannot be empty")
    private String status;

    private UUID assigneeId; 

    @NotNull(message = "the duration field cannot be null")
    @Positive(message = "the duration field must be positive")
    private Integer duration;
}