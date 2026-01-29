package com.psem.securityBasicAuth.controller;

import com.psem.securityBasicAuth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;


@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/signin")
    public ResponseEntity<String> getRole(Principal principal) {

        String username = principal.getName();
        String userRole = userService.getRole(username);

    return new ResponseEntity<>(userRole, HttpStatus.OK);
    }
}
