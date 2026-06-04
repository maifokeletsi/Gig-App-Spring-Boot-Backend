package com.example.connectednodes.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {

    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    /**
     * Generate a JWT with subject (email) and extra claims.
     *
     * @param email  user email (used as subject)
     * @param claims additional claims to include (e.g. roles, userId)
     * @return signed JWT token string
     */
    public String generateToken(String email, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims) // custom claims
                .setSubject(email) // subject (unique identifier)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extract all claims from token.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Extract subject (email) from token.
     */
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Extract a specific claim (e.g. "role", "userId").
     */
    public <T> T extractClaim(String token, String claimKey, Class<T> requiredType) {
        return extractAllClaims(token).get(claimKey, requiredType);
    }

    /**
     * Validate JWT signature and expiration.
     */
    public boolean isTokenValid(String token) {
        try {
            extractAllClaims(token); // will throw if expired or invalid
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
