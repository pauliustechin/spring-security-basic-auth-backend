package com.psem.securityBasicAuth.security.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

// user response DTO when user signs in
@Data
@AllArgsConstructor
public class UserInfoResponse {

    private Long userId;
    private String username;

    private List<String> roles;

}
