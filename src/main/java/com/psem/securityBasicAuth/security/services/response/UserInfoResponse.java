package com.psem.securityBasicAuth.security.services.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserInfoResponse {

    private Long userId;
    private String username;

    private List<String> roles;

}
