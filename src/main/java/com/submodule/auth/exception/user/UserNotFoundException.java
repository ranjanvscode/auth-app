package com.submodule.auth.exception.user;

import com.submodule.auth.exception.base.AuthAppException;

public class UserNotFoundException extends AuthAppException {

    public UserNotFoundException(String email) {
        super("User not found with email: " + email);
    }

    public UserNotFoundException() {
        super("User not found");
    }
}
