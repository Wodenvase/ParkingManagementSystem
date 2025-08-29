package com.example.user.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final String DEFAULT_SECRET = "dev-secret-please-change-this-key-32bytes-min";

    public static String generateToken(String username, String role) {
        String secret = System.getenv().getOrDefault("JWT_SECRET", DEFAULT_SECRET);
        byte[] key = secret.getBytes(StandardCharsets.UTF_8);
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(username)
                .addClaims(Map.of("role", role))
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(3600)))
                .signWith(Keys.hmacShaKeyFor(key), SignatureAlgorithm.HS256)
                .compact();
    }
}
