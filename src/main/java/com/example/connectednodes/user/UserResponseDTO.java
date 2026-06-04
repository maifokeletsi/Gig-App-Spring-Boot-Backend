package com.example.connectednodes.user;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class UserResponseDTO {
    private Long id;
    private String email;
    private String cellPhoneNum;
    private String socialMediaName;
    private String socialMediaUsername;
    private Set<String> roles; // just role names (e.g., ROLE_USER, ROLE_ADMIN)
}
