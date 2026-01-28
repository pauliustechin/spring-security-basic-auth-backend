package com.psem.securityBasicAuth.model;

import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String password;

    // Create constructor without userId for initializing default users with CommandLineRunner.
    public User(String username, @Nullable String password) {
        this.username = username;
        this.password = password;
    }
}
