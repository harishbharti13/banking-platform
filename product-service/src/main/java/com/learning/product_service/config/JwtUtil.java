package com.learning.product_service.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secretKey;
    public JwtUtil(@Value("${jwt.secret}") String secretKey) {
        this.secretKey = secretKey;
    }

    // Generate token
    public String generateToken(String username, List<String> roles) {
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", roles) // Add roles to token
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1-day expiration
                .signWith(SignatureAlgorithm.HS256, secretKey) // Use HS256 with secretKey
                .compact();
    }

    // Validate token
    public boolean validateToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(secretKey) // Use the same secret key for validation
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            System.out.println("Username: " + claims.getSubject());
            System.out.println("Roles: " + claims.get("roles"));
            Date expiration = claims.getExpiration();
            return expiration.after(new Date()); // Ensure the token is not expired
        } catch (Exception e) {
            System.out.println("JWT Validation Error: " + e.getMessage());
            return false;
        }
    }

    // Extract username from token
    public String extractUsername(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey) // Ensure same secret key is used for extraction
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        } catch (Exception e) {
            System.out.println("Error extracting username: " + e.getMessage());
            return null;
        }
    }

    // Extract roles from token
    public List<String> extractRoles(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey) // Ensure same secret key is used for extraction
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .get("roles", List.class); // Extract roles from claims
        } catch (Exception e) {
            System.out.println("Error extracting roles: " + e.getMessage());
            return null;
        }
    }
}
