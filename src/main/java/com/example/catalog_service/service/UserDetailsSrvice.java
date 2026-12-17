package com.example.catalog_service.service;

import com.example.catalog_service.entity.RegisterUserRequest;
import com.example.catalog_service.entity.UserResponse;
import com.example.catalog_service.entity.Users;
import com.example.catalog_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsSrvice {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDetailsSrvice(UserRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterUserRequest registerUserRequest){
       if(userRepository.findByUsername(registerUserRequest.getUsername()).isPresent()){
           throw  new RuntimeException("User Already Exists");
       }
        Users user = new Users();
        user.setUsername(registerUserRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        user.setRole(registerUserRequest.getRole());
       Users savedUser=  userRepository.save(user);
       return  new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }


}
