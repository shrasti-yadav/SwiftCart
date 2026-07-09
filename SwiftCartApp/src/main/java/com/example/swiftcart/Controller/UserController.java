package com.example.swiftcart.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;
import com.example.swiftcart.service.*;
import jakarta.validation.Valid;

@RestController @RequestMapping("/api/users") @CrossOrigin(origins = "*")
public class UserController {
    private final UserService serv;
    @Autowired public UserController(UserService serv) { this.serv = serv; }

    @PostMapping public ResponseEntity<ApiResponseDTO<UserResponseDTO>> create(@Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(ApiResponseDTO.success("User created", serv.createUser(dto)));
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponseDTO<UserResponseDTO>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getUserById(id)));
    }
    @PatchMapping("/{id}") public ResponseEntity<ApiResponseDTO<UserResponseDTO>> update(@PathVariable Long id, @RequestBody UpdateUserRequestDto dto) {
        return ResponseEntity.ok(ApiResponseDTO.success("Updated", serv.updateUser(id, dto)));
    }
    @DeleteMapping("/{id}") public ResponseEntity<ApiResponseDTO<String>> delete(@PathVariable Long id) {
        serv.deleteUser(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Deleted"));
    }
}