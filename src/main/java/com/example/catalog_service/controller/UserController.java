package com.example.catalog_service.controller;

import com.example.catalog_service.entity.RegisterUserRequest;
import com.example.catalog_service.entity.Role;
import com.example.catalog_service.entity.UserResponse;
import com.example.catalog_service.entity.Users;
import com.example.catalog_service.service.UserDetailsSrvice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    private final UserDetailsSrvice userDetailsSrvice;

    public UserController(UserDetailsSrvice userDetailsSrvice) {
        this.userDetailsSrvice = userDetailsSrvice;
    }


    @PostMapping(value = "/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest){
        registerUserRequest.setRole(Role.USER);
      UserResponse userResponse=  userDetailsSrvice.register(registerUserRequest);
        return  ResponseEntity.ok(userResponse);
    }



}
