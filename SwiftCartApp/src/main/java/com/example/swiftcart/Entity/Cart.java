package com.example.swiftcart.Entity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "carts") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Cart {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne @JoinColumn(name = "user_id")
    private User user;
}