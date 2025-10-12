package com.demo.myapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Users {
    @Id
    private String username;
    private String password;
    private Boolean enabled;
    private String role;
}
