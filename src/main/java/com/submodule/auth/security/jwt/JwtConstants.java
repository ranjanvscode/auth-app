package com.submodule.auth.security.jwt;

public final class JwtConstants {

    private JwtConstants() {
        throw new AssertionError("Utility class");
    }

    public static final String CLAIM_EMAIL = "email";
    public static final String CLAIM_ROLES = "roles";
    public static final String CLAIM_TOKEN_TYPE = "type";

    public static final String AUTH_SCHEME_BEARER = "Bearer ";
}
