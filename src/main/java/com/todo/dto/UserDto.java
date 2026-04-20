package com.todo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private UUID id;

    @NotBlank(message = "the name field cannot be empty")
    @Size(max = 100, message = "the name field cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "the lastName field cannot be empty")
    @Size(max = 100, message = "the lastName field cannot exceed 100 characters")
    private String lastName;

    @NotBlank(message = "the email field cannot be empty")
    @Email(message = "the email field must be a valid email")
    @Size(max = 100, message = "the email field cannot exceed 100 characters")
    private String email;

    @NotNull(message = "the status field cannot be null")
    private String status;
}
