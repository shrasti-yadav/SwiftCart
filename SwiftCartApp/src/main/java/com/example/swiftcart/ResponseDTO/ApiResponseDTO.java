package com.example.swiftcart.ResponseDTO;

import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class ApiResponseDTO<T> {
    private String message;
    private boolean success;
    private T data;

    
    public static <T> ApiResponseDTO<T> success(String msg, T data) {
        return ApiResponseDTO.<T>builder()
                .message(msg)
                .success(true)
                .data(data)
                .build();
    }

    
    public static <T> ApiResponseDTO<T> success(T data) {
        return ApiResponseDTO.<T>builder()
                .message("Operation successful")
                .success(true)
                .data(data)
                .build();
    }

    
    public static <T> ApiResponseDTO<T> error(String msg) {
        return ApiResponseDTO.<T>builder()
                .message(msg)
                .success(false)
                .data(null)
                .build();
    }
}