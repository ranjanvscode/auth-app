package com.submodule.auth.service;

import com.submodule.auth.entity.Role;
import com.submodule.auth.entity.User;
import com.submodule.auth.enums.RoleName;

import java.util.UUID;

public interface RoleService {

    Role getDefaultUserRole();
    Role getRole(RoleName roleName);
    void assignRole(User user, RoleName roleName);
    void assignRole(UUID userId, RoleName roleName);
    void removeRole(User user, RoleName roleName);
    void removeRole(UUID userId, RoleName roleName);

}
