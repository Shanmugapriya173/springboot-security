package com.demo.myapp;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class MyPasswordEncoder {

    public static void main(String[] args) {
        BCryptPasswordEncoder bp = new BCryptPasswordEncoder();
        System.out.println(bp.encode("password"));
    }
}
