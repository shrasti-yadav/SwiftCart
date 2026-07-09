package com.example.swiftcart.ResponseDTO;
import lombok.*;
import java.time.LocalDateTime;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class OrderResponseDTO {
    private Long id;
    private String orderNumber;
    private LocalDateTime orderDate;
    private double totalAmount;
    private String status;
    private Long userId;
}