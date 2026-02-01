package com.ticketing.gateway.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private static final String SECRET_KEY = "your-secret-key-change-in-production-min-256-bits-long";

    public DecodedJWT validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
            return JWT.require(algorithm)
                    .build()
                    .verify(token);
        } catch (Exception e) {
            throw new RuntimeException("Invalid JWT token");
        }
    }

    public String extractUsername(String token) {
        DecodedJWT jwt = validateToken(token);
        return jwt.getSubject();
    }

    public String extractUserId(String token) {
        DecodedJWT jwt = validateToken(token);
        return jwt.getClaim("userId").asString();
    }
}

