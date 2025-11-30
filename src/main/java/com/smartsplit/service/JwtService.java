package com.smartsplit.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Service
public class JwtService {

    private static final String RAW_SECRET =
            "THIS_IS_A_LONG_256_BIT_SECRET_KEY_FOR_JWT_123456";

    private final SecretKey key = Keys.hmacShaKeyFor(
            RAW_SECRET.getBytes(StandardCharsets.UTF_8)
    );

    public String generate(String email) {
        return Jwts.builder()
                .setSubject(email)
                .signWith(key)
                .compact();
    }
}
