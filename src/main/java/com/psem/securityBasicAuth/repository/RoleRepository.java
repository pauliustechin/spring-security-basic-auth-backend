package com.psem.securityBasicAuth.repository;

import com.psem.securityBasicAuth.model.AppRole;
import com.psem.securityBasicAuth.model.Role;
import com.psem.securityBasicAuth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);
    Role findByUserId(Long userId);
}
