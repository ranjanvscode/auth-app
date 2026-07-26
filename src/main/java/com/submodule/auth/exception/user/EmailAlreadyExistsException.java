package com.submodule.auth.exception.user;

import com.submodule.auth.exception.base.AuthAppException;

public class EmailAlreadyExistsException extends AuthAppException {

    public EmailAlreadyExistsException(String email) {
        super("Email already exists: " + email);
    }
}
