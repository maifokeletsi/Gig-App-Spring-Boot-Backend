package com.example.connectednodes.user;

import lombok.Data;

@Data
public class UpdatePasswordRequestDTO {
    private String email;
    private String newPassword;
}