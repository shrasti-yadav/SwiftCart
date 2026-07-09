package com.example.swiftcart.RequestDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class UpdateOrderRequestDTO {
    private String status;
}