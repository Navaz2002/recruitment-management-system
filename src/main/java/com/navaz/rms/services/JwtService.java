package com.navaz.rms.services;

import com.navaz.rms.configurations.JwtConfig;
import com.navaz.rms.entities.Role;
import com.navaz.rms.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@AllArgsConstructor
@Service
public class JwtService {

    private final JwtConfig jwtConfig;

    public String generateAccessToken(User user) {

        return generateToken(user, jwtConfig.getAccessTokenExpiration());

    }

    private String generateToken(User user, long expirationTime) {

        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("role", user.getRole().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * expirationTime))
                .signWith(jwtConfig.getSecretKey())
                .compact();
    }

    public String generateRefreshToken(User user) {

        return generateToken(user, jwtConfig.getRefreshTokenExpiration());

    }

    public boolean isValid(String token) {

        try {
            Claims claims = getClaims(token);
            return claims.getExpiration().after(new Date());
        }
        catch (JwtException e) {
            return false;
        }
    }

    private Claims getClaims(String token) {

        return Jwts.parser()
                .verifyWith(jwtConfig.getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    public Long getUserId(String token) {

        return Long.parseLong(getClaims(token).getSubject());

    }

    public Role getRole(String token) {

        return Role.valueOf(getClaims(token).get("role", String.class));

    }

}
