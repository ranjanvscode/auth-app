package com.submodule.auth.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "security.jwt")
public class JwtProperties {

    private String secret;

    private String issuer;

    private long accessTtlSeconds;

    private long refreshTtlSeconds;

    private String header;

    private String prefix;

    private String refreshTokenCookieName;

    private boolean cookieHttpOnly;

    private boolean cookieSecure;

    private String cookieSameSite;
}
