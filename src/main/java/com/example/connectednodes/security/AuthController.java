package com.example.connectednodes.security;

import com.example.connectednodes.user.UserRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final RegistrationLogInService registrationLogInService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRequestDTO request) {
        try {
            String token = registrationLogInService.registerUserAndIssueToken(request);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "token", token
            ));
        } catch (RuntimeException ex) {
            return ResponseEntity.ok(Map.of(
                    "success", false,
                    "message", ex.getMessage()
            ));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            String token = registrationLogInService.login(req);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "token", token
            ));
        } catch (RuntimeException ex) {
            return ResponseEntity.ok(Map.of(
                    "success", false,
                    "message", ex.getMessage()
            ));
        }
    }



    @GetMapping
    public String register() {
        return "Hello World";
    }
}