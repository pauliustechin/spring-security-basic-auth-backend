package com.psem.securityBasicAuth.controller;

import com.psem.securityBasicAuth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    // authorize user end point
    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping("/user")
    public String userEndPoint(Principal principal){

        String username = principal.getName();
        List<String> roles = userService.getRoles(username).stream().map(role -> role.getRoleName().toString()).toList();

        return "Hello " + username + "!!!" +
                " Your roles are: " + roles + ".";
    }

    // authorize admin end point
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/admin")
    public String adminEndPoint(Principal principal){

        String username = principal.getName();
        List<String> roles = userService.getRoles(username).stream().map(role -> role.getRoleName().toString()).toList();

        return "Hello " + username + "!!!" +
                " Your roles are: " + roles + ".";
    }

}
