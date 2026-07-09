package com.example.swiftcart.RequestDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class ProductRequestDTO {
    private String name;
    private String description;
    private double price;
    private Integer stockQuantity;
    private String category;
    private String brand;
    private String imageUrl;
    private String sku;
    private Boolean isAvailable;
}