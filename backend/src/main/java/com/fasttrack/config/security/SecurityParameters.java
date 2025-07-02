package com.fasttrack.config.security;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class SecurityParameters {
    @Value("${jwt.token.prefix}")
    private String tokenPrefix;

    @Value("${jwt.header}")
    private String header;

    @Value("${jwt.expiration.time}")
    private Long expirationTime;

    @Value("${jwt.secret.key}")
    private String secret;

    @Value("${jwt.claim.key}")
    private String claimName;
}
