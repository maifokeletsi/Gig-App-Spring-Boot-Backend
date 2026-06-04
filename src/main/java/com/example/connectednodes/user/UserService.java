package com.example.connectednodes.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Create with Default Role
    public UserResponseDTO createUser(User user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash())); // hash password

        // ✅ Ensure user always has at least ROLE_USER
        Role defaultRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role ROLE_USER not found"));

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Set.of(defaultRole));
        }

        User saved = userRepository.save(user);
        return mapToDTO(saved);
    }

    public UserResponseDTO createUserAdmin(User user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash())); // hash password

        Role defaultRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Default role ROLE_ADMIN not found"));

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Set.of(defaultRole));
        }

        User saved = userRepository.save(user);
        return mapToDTO(saved);
    }

    public UserResponseDTO createUserServiceProvider(User user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash())); // hash password

        Role defaultRole = roleRepository.findByName("ROLE_SERVICE_PROVIDER")
                .orElseThrow(() -> new RuntimeException("Default role SERVICE_PROVIDER not found"));

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Set.of(defaultRole));
        }

        User saved = userRepository.save(user);
        return mapToDTO(saved);
    }


    // Read All
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Read One
    public UserResponseDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Update
    public UserResponseDTO updateUser(Long id, UserUpdateDTO userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setEmail(userDetails.getEmail());
        user.setCellPhoneNum(userDetails.getCellPhoneNum());
        user.setSocialMediaName(userDetails.getSocialMediaName());
        user.setSocialMediaUsername(userDetails.getSocialMediaUsername());



        User updated = userRepository.save(user);
        return mapToDTO(updated);
    }

    // ✅ Update Password by Email
    public String updatePassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User with email " + email + " not found"));

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        return "Password Was Successfully Updated";
    }

    // ✅ Check if user exists by email
    public boolean ifUserExistByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    // Delete
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Mapper
    private UserResponseDTO mapToDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .cellPhoneNum(user.getCellPhoneNum())
                .socialMediaName(user.getSocialMediaName())
                .socialMediaUsername(user.getSocialMediaUsername())
                .roles(user.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet()))
                .build();
    }
}
