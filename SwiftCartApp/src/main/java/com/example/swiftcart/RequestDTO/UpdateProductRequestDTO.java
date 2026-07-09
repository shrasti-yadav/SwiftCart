package com.example.swiftcart.RequestDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class UpdateProductRequestDTO {
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private String category;
    private String brand;
    private String imageUrl;
    private String sku;
    private Boolean isAvailable;
}