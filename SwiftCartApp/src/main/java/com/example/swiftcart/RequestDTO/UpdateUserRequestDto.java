package com.example.swiftcart.RequestDTO;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class UpdateUserRequestDto {
    private String username;
    private String email;
    private String password;
    private String role;
}