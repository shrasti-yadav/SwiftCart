package com.example.swiftcart.Exception;

import com.example.swiftcart.ResponseDTO.ApiResponseDTO;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseDTO<String>> handleNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(
                ApiResponseDTO.error(ex.getMessage()), 
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponseDTO<String>> handleDuplicate(DuplicateResourceException ex) {
        return new ResponseEntity<>(
                ApiResponseDTO.error(ex.getMessage()), 
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDTO<String>> handleGeneral(Exception ex) {
        return new ResponseEntity<>(
                ApiResponseDTO.error("An error occurred: " + ex.getMessage()), 
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}