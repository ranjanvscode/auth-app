package com.submodule.auth.exception.role;

import com.submodule.auth.enums.RoleName;
import com.submodule.auth.exception.base.AuthAppException;

public class RoleNotFoundException extends AuthAppException {
    public RoleNotFoundException(RoleName roleName) {
        super(roleName.name());
    }
}
