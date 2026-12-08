package com.example.catalog_service.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
public class AuthRequest {

    private String username;

    private String password;

}
