package com.example.swiftcart.Entity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "products") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private double price;
    private Integer stockQuantity;
    private String category;
    private String brand;
    private String imageUrl;
    @Column(unique = true)
    private String sku;
    private Boolean isAvailable;
}