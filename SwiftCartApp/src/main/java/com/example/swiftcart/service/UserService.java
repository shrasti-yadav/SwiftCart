package com.example.swiftcart.service;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.UserResponseDTO;

public interface UserService {
    UserResponseDTO createUser(UserRequestDto dto);
    UserResponseDTO getUserById(Long id);
    UserResponseDTO updateUser(Long id, UpdateUserRequestDto dto);
    UserResponseDTO updateUser(Long id, UserRequestDto dto);
    void deleteUser(Long id);
}