package com.demo.myapp.controller;

import com.demo.myapp.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/")
    public String sayHello() {
        return "Hello guest";
    }

    @GetMapping("/user")
    public String user() {
        return "Hello USER";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Hello ADMIN";
    }

    @GetMapping("/method-level-security")
    public String methodLevelSec() {
        return adminService.getMsg();
    }
}
