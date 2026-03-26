package com.example.wealthify.controller;

import com.example.wealthify.ResponseDTO.LoginResponse;
import com.example.wealthify.ResponseDTO.RegisterResponse;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.models.LoginModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ApiResponse<RegisterResponse> registerUser(@RequestBody UserModel user) {

        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> loginUser(@RequestBody LoginModel loginData) {
        return userService.verifyUser(loginData);

    }

    @PostMapping("/logout")
    public ApiMessageResponse logoutUser() {
        return userService.logoutUser();
    }

    @DeleteMapping("/delete/{id}")
    public ApiMessageResponse deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }
}
