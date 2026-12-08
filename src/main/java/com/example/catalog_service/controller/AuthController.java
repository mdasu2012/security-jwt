package com.example.catalog_service.controller;

import com.example.catalog_service.entity.AuthRequest;
import com.example.catalog_service.util.JWTUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

@Autowired
private AuthenticationManager authenticationManager;

@Autowired
private JWTUtil jwtUtil;

    @PostMapping(value = "/authenticate")
    public String generateTolen(@RequestBody AuthRequest authRequest){
      try{
          authenticationManager.authenticate(
                  new UsernamePasswordAuthenticationToken(
                          authRequest.getUsername(), authRequest.getPassword()));
          //TODO: create new JWT TOKEN
        return   jwtUtil.generateToken(authRequest.getUsername());


      }catch (Exception ex){
          throw ex;
      }
    }

}
