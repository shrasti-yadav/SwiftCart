package com.example.swiftcart.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.swiftcart.Entity.User;
import com.example.swiftcart.Exception.ResourceNotFoundException;
import com.example.swiftcart.Repository.UserRepository;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.UserResponseDTO;

@Service @Transactional
public class UserServiceimpl implements UserService {
    private final UserRepository userRepo;
    @Autowired public UserServiceimpl(UserRepository userRepo) { this.userRepo = userRepo; }

    private UserResponseDTO mapToDTO(User u) {
        return UserResponseDTO.builder().id(u.getId()).username(u.getUsername()).email(u.getEmail()).password(u.getPassword()).role(u.getRole()).build();
    }

    @Override public UserResponseDTO createUser(UserRequestDto dto) {
        User u = User.builder().username(dto.getUsername()).email(dto.getEmail()).password(dto.getPassword()).role(dto.getRole()).build();
        return mapToDTO(userRepo.save(u));
    }
    @Override public UserResponseDTO getUserById(Long id) {
        return mapToDTO(userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id)));
    }
    @Override public UserResponseDTO updateUser(Long id, UpdateUserRequestDto dto) {
        User u = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        if(dto.getUsername() != null) u.setUsername(dto.getUsername());
        if(dto.getEmail() != null) u.setEmail(dto.getEmail());
        if(dto.getPassword() != null) u.setPassword(dto.getPassword());
        if(dto.getRole() != null) u.setRole(dto.getRole());
        return mapToDTO(userRepo.save(u));
    }
    @Override public UserResponseDTO updateUser(Long id, UserRequestDto dto) {
        User u = userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        u.setUsername(dto.getUsername()); u.setEmail(dto.getEmail()); u.setPassword(dto.getPassword()); u.setRole(dto.getRole());
        return mapToDTO(userRepo.save(u));
    }
    @Override public void deleteUser(Long id) { userRepo.deleteById(id); }
}