package com.example.wealthify.services;

import com.example.wealthify.ResponseDTO.LoginResponse;
import com.example.wealthify.ResponseDTO.RegisterResponse;
import com.example.wealthify.ResponseDTO.UserDTO;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.models.LoginModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.UserRepo;
import org.apache.catalina.UserDatabase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private AuthenticationManager authenticationManager;


    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JWTTokenService jwtTokenService;

    public ApiResponse<RegisterResponse> registerUser(UserModel user) {
        UserModel userData = new UserModel();
        userData.setPassword(encoder.encode(user.getPassword()));
        userData.setName(user.getName());
        userData.setEmail(user.getEmail());
        userData.setIs_family_head(user.getIs_family_head());

        userRepo.save(userData);

        RegisterResponse registerResponse = new RegisterResponse();
        registerResponse.setId(userData.getId());

        UserDTO userDTO = new UserDTO();
        userDTO.setName(userData.getName());
        userDTO.setEmail(userData.getEmail());
        userDTO.setIs_family_head(userData.getIs_family_head());

        registerResponse.setUser(userDTO);

        return new ApiResponse<>(true, registerResponse, "User registered successfully");
    }

    public ApiResponse<LoginResponse> verifyUser(LoginModel loginData) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginData.getEmail(), loginData.getPassword()
        ));

        UserModel userData = userRepo.findByEmail(loginData.getEmail());

        LoginResponse loginResponse = new LoginResponse();
        String token = jwtTokenService.getJWTtoken(loginData.getEmail(), userData.getId());

        UserDTO userDTO = new UserDTO();
        userDTO.setName(userData.getName());
        userDTO.setEmail(userData.getEmail());
        userDTO.setIs_family_head(userData.getIs_family_head());

        loginResponse.setToken(token);
        loginResponse.setUser(userDTO);

        if(authentication.isAuthenticated()) {
            return new ApiResponse<LoginResponse>(true, loginResponse,"User authenticated successfully");
        }
        else{
            return new ApiResponse<>(false, null,"Invalid email or password");
        }
    }

    public ApiMessageResponse logoutUser() {
        return new ApiMessageResponse(true, "User logged out successfully");
    }

    public ApiMessageResponse deleteUser(int id) {
        UserModel user = userRepo.findById(id).get();
        user.setIs_active(false);
        userRepo.save(user);
        return new ApiMessageResponse(true, "User deleted successfully");
    }
}
