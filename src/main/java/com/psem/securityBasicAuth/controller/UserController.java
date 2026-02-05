package com.psem.securityBasicAuth.controller;

import com.psem.securityBasicAuth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    // add authorization for user role
    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping("/user")
    public String userEndPoint(Principal principal){

        String username = principal.getName();
        String role = userService.getRole(username);

        return "Hello " + username + "!!!" +
                " Your role is: " + role;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/admin")
    public String adminEndPoint(Principal principal){

        String username = principal.getName();
        String role = userService.getRole(username);

        return "Hello " + username + "!!!" +
                " Your role is: " + role;
    }

    @GetMapping("/signin")
    public String signIn(Principal principal){

        return "Login is successful";
    }
}
