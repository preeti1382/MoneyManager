package com.business.MoneyManager.security;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    // token validity : 24hrs
    private static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000;

    // secret key
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // genrate token
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email) // to whom the token belongs to
                .setIssuedAt(new Date()) // token creation time
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key) // sign token
                .compact();
    }

    // extract token from
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }

    // validate token
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
