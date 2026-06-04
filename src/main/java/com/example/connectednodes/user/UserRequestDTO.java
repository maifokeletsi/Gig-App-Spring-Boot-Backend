package com.example.connectednodes.user;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String email;
    private String password; // plain password from frontend
    private String cellPhoneNum;
    private String socialMediaName;
    private String socialMediaUsername;
}
