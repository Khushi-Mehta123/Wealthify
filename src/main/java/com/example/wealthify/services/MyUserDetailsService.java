package com.example.wealthify.services;

import com.example.wealthify.models.UserModel;
import com.example.wealthify.models.UserPrinciple;
import com.example.wealthify.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;

    public MyUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserModel userData =  userRepo.findByEmail(email);

        if(userData == null) {
            throw new UsernameNotFoundException(email);
        }
        return new UserPrinciple(userData);
    }
}
