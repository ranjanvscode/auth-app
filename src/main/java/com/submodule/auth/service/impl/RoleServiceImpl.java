package com.submodule.auth.service.impl;

import com.submodule.auth.entity.Role;
import com.submodule.auth.entity.User;
import com.submodule.auth.enums.RoleName;
import com.submodule.auth.exception.role.RoleNotFoundException;
import com.submodule.auth.exception.user.UserNotFoundException;
import com.submodule.auth.repository.RoleRepository;
import com.submodule.auth.repository.UserRepository;
import com.submodule.auth.service.RoleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl  implements RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    @Override
    public Role getDefaultUserRole() {
        return roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() ->
                        new RoleNotFoundException(RoleName.ROLE_USER));

    }

    @Override
    public Role getRole(RoleName roleName) {
        return roleRepository.findByName(roleName)
                .orElseThrow(() -> new RoleNotFoundException(roleName));
    }

    @Override
    @Transactional
    public void assignRole(User user, RoleName roleName) {
        Role role = getRole(roleName);
        user.getRoles().add(role);
    }

    @Override
    @Transactional
    public void assignRole(UUID userId, RoleName roleName) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RoleNotFoundException(roleName));
        Role role = getRole(roleName);
        user.getRoles().add(role);
    }

    @Override
    @Transactional
    public void removeRole(User user, RoleName roleName) {
        user.getRoles().removeIf(
                role -> Objects.equals(role.getName(), roleName.name())
        );
    }

    @Override
    @Transactional
    public void removeRole(UUID userId, RoleName roleName) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RoleNotFoundException(roleName));
        Role role = getRole(roleName);
        user.getRoles().removeIf(
                role1 -> Objects.equals(role1.getName(), roleName.name())
        );
    }
}
