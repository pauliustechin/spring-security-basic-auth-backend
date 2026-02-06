package com.psem.securityBasicAuth.service;

import com.psem.securityBasicAuth.model.Role;
import com.psem.securityBasicAuth.model.User;
import com.psem.securityBasicAuth.repository.RoleRepository;
import com.psem.securityBasicAuth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;


    @Override
    public List<Role> getRoles(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Long userId = user.getUserId();

        List<Role> roles = roleRepository.findByUserId(userId);

        return roles;
    }
}
