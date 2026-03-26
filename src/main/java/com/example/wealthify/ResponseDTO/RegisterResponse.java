package com.example.wealthify.ResponseDTO;

import lombok.Data;

import java.util.Date;

@Data
public class RegisterResponse {
    private Integer id;
    private UserDTO user;
}
