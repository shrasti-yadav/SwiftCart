package com.example.swiftcart.RequestDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class PlaceOrderRequestDTO {
    private Long userId;
}