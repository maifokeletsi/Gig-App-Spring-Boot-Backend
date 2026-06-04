package com.example.connectednodes.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // CREATE
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    // CREATE
    @PostMapping("/admin")
    public ResponseEntity<UserResponseDTO> createUserAdmin(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUserAdmin(user));
    }

    // CREATE
    @PostMapping("/service-provider")
    public ResponseEntity<UserResponseDTO> createUserServiceProvider(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUserServiceProvider(user));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // READ ONE
    @GetMapping("/validate-user")
    public boolean getValidateUserByEmail(@RequestParam String email) {
        return userService.ifUserExistByEmail(email);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserUpdateDTO user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    // UPDATE PASSWORD
    @PutMapping("/update-password")
    public ResponseEntity<String> updatePassword(@RequestBody UpdatePasswordRequestDTO request) {
        return ResponseEntity.ok(userService.updatePassword(request.getEmail(), request.getNewPassword()));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
