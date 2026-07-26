package com.submodule.auth.config;

import com.submodule.auth.entity.Role;
import com.submodule.auth.entity.User;
import com.submodule.auth.enums.RoleName;
import com.submodule.auth.repository.RoleRepository;
import com.submodule.auth.repository.UserRepository;
import com.submodule.auth.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    @Value("${app.admin.name}")
    private String adminName;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) {

        createRoles();
        createAdminUser();
    }

    private void createRoles() {

        createRole(RoleName.ROLE_USER);
        createRole(RoleName.ROLE_ADMIN);
        createRole(RoleName.ROLE_MODERATOR);
        createRole(RoleName.ROLE_ADMINISTRATOR);
    }

    private void createRole(RoleName roleName) {

        if (!roleRepository.existsByName(roleName)) {

            Role role = new Role();
            role.setName(roleName);

            roleRepository.save(role);

            System.out.println("Created role : " + roleName);
        }

    }

    private void createAdminUser() {

        // Already exists?
        if (userRepository.existsByEmail(adminEmail)) {
            return;
        }

        Role adminRole = roleService.getRole(RoleName.ROLE_ADMIN);

        Role userRole = roleService.getRole(RoleName.ROLE_USER);

        User admin = new User();

        admin.setName(adminName);
        admin.setEmail(adminEmail);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setEnabled(true);

        admin.setRoles(Set.of(adminRole, userRole));

        userRepository.save(admin);

        System.out.println("Admin user created.");
    }
}
