package com.psem.securityBasicAuth.controller;

import com.psem.securityBasicAuth.model.User;
import com.psem.securityBasicAuth.repository.RoleRepository;
import com.psem.securityBasicAuth.repository.UserRepository;
import com.psem.securityBasicAuth.security.response.UserInfoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    // authenticate user and send user info to front end
    @GetMapping("/signin")
    public ResponseEntity<UserInfoResponse> signInAndGetUserDetails(Principal principal){

        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User doesn't exist!"));

        List<String> roles = roleRepository.findByUserId(user.getUserId()).stream()
                .map(role -> role.getRoleName().toString())
                .collect(Collectors.toList());

        UserInfoResponse response = new UserInfoResponse(user.getUserId(), user.getUsername(), roles);

        return ResponseEntity.ok(response);
    }

    // set user (principal) unauthenticated
    @GetMapping("/signout")
    public ResponseEntity<String> signOut(){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication != null){
            authentication.setAuthenticated(false);
        }

        return new ResponseEntity<>("User has been signed out", HttpStatus.OK);

    }

}
