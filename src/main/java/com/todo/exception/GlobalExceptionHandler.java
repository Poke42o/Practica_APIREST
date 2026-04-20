package com.todo.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.todo.dto.ErrorResponseDto;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDto> handleRuntimeException(
            RuntimeException ex, HttpServletRequest request) {
        HttpStatusCode status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorResponseDto response = ErrorResponseDto.builder()
        .message("Se presento un error inesperado, intenta mas tarde")
        .succes(false)
        .build();
        return new ResponseEntity<>(response, status);
    }

        @ExceptionHandler(NoDataFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNoDataFoundException(
            NoDataFoundException ex, HttpServletRequest request) {
                String detail = ex.getMessage();
        HttpStatusCode status = HttpStatus.NOT_FOUND;
        ErrorResponseDto response = ErrorResponseDto.builder()
        .message("No se encontró el recurso")
        .succes(false).details(List.of(detail))
        .build();
        return new ResponseEntity<>(response, status);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());
        HttpStatusCode status = HttpStatus.BAD_REQUEST;
        ErrorResponseDto response = ErrorResponseDto.builder()
        .message("Solicitud invalida o mal formada")
        .succes(false)
        .details(details)
        .build();
        return new ResponseEntity<>(response, status);
    }

    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ErrorResponseDto> handleBusinessRuleException(
            BusinessRuleException ex, HttpServletRequest request) {
        
        HttpStatusCode status = HttpStatus.BAD_REQUEST; 
        ErrorResponseDto response = ErrorResponseDto.builder()
            .message("Regla de negocio violada")
            .succes(false)
            .details(List.of(ex.getMessage()))
            .build();
            
        return new ResponseEntity<>(response, status);
    }
    //implementar otra excepcion para manejar el bad request, message y detalles
}
