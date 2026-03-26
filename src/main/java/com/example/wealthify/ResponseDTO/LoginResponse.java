package com.example.wealthify.ResponseDTO;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private UserDTO user;
}
