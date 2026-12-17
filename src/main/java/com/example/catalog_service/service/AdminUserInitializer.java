package com.example.catalog_service.service;

import com.example.catalog_service.entity.Role;
import com.example.catalog_service.entity.Users;
import com.example.catalog_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer  implements  CommandLineRunner{


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&user name "+userRepository.findByUsername("dasu"));
        if(userRepository.findByUsername("admin").isEmpty()){
            Users user = new Users("admin", passwordEncoder.encode("admin123"), Role.ADMIN);
            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&user name "+user.toString());
            userRepository.save(user);
        }
        if(userRepository.findByUsername("user").isEmpty()){
            Users user = new Users("user", passwordEncoder.encode("user123"), Role.USER);
            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&user name "+user.toString());
            userRepository.save(user);
        }
    }
}
