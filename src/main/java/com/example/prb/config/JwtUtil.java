package com.example.prb.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;   // ✅ ADD

import java.security.Key;
import java.util.Date;

@Component   // ✅ VERY IMPORTANT
public class JwtUtil {

	private static final String SECRET = "mysecretkeymysecretkeymysecretkey12345";

	private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
    public static String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key)
                .compact();
    }

    public static String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // ✅ SIMPLIFY THIS METHOD
    public String extractUsername(String token) {
        return extractEmail(token);
    }
}