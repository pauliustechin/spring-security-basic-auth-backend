package com.psem.securityBasicAuth.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    // add authorization for user role
    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping("/user")
    public String userEndPoint(){
        return "Hello user";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/admin")
    public String adminEndPoint(){
        return "Hello admin";
    }
}
