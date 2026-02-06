package com.psem.securityBasicAuth.service;

import com.psem.securityBasicAuth.model.Role;

import java.util.List;

public interface UserService {
    List<Role> getRoles(String username);
}
