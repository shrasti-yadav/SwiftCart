package com.example.swiftcart.ResponseDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String role;
}