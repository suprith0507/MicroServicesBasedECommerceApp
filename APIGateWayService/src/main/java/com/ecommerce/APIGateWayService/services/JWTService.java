package com.ecommerce.APIGateWayService.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.List;

@Service
public class JWTService {

    @Value("${jwt.secretkey}")
    private String secret;

    public SecretKey generateSecretKey() {
        byte[] keyBytes = Base64.getDecoder().decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUsernameFromToken(String token) {
        Claims claims = Jwts.parser().
                verifyWith(generateSecretKey()).
                build().
                parseSignedClaims(token).getBody();
        return claims.getSubject();
    }
    public List<String> extractRolesFromToken(String token) {
        Claims claims=Jwts.parser().verifyWith(generateSecretKey()).build().parseClaimsJws(token).getBody();
        return claims.get("Roles",List.class);
    }
}
