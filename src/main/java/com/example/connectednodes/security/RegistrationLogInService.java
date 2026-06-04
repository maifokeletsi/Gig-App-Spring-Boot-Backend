package com.example.connectednodes.security;


import com.example.connectednodes.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RegistrationLogInService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional(readOnly = true)
    public String login(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail()).orElse(null);
        if (user != null) {
            if (passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
                Map<String, Object> claims = Map.of(
                        "id", user.getId(),
                        "name", user.getSocialMediaUsername(),
                        "roles", user.getRoles(),
                        "message", "You Have Successfully Lodged In"
                );
                return jwtUtil.generateToken(user.getEmail(), claims);
            }
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Your Is Password Invalid.");
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User With Email " + req.getEmail().toUpperCase() + " Does NOT Exists.");
    }

    @Transactional
    public String registerUserAndIssueToken(UserRequestDTO req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You Already Have OPENED Account With Email " + req.getEmail().toUpperCase() +
                            ".\nPlease Try To Reset Password Or Create A New Account With A Different Email."
            );
        }

        User entity = User.builder()
                .email(req.getEmail().toLowerCase().trim())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .cellPhoneNum(req.getCellPhoneNum())
                .socialMediaName(req.getSocialMediaName())
                .socialMediaUsername(req.getSocialMediaUsername())
                .build();

        UserResponseDTO userResponseDTO = userService.createUser(entity);

        // Add minimal claims
        Map<String, Object> claims = Map.of(
                "id", userResponseDTO.getId(),
                "name", userResponseDTO.getSocialMediaUsername(),
                "roles",  userResponseDTO.getRoles(),
                "message", "You Have Successfully Created The Account"
        );

        return jwtUtil.generateToken(entity.getEmail(), claims);
    }

}
