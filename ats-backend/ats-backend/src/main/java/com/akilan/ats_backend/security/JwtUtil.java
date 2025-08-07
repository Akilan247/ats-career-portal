package com.akilan.ats_backend.security;

import com.akilan.ats_backend.service.CustomUserDetailsService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Collection;
import java.util.Date;

@Component
public class JwtUtil {

//    @Value("${jwt.secret}")
//    private String jwtSecret;

//    @Value("${jwt.expirationMs}")
//    private int jwtExpirationMs;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    private final String SECRET = "my-secret-key-that-is-long-enough-1234567890!@#";
    private final SecretKey jwtSecret = Keys.hmacShaKeyFor(SECRET.getBytes());
    private final long jwtExpirationMs = 1000 * 60 * 30;

    // Generate token from username
    public String generateToken(String username) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        System.out.println(userDetails.toString());
        String role = "ROLE_USER";

        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

        System.out.println(authorities.toString());
        if (authorities != null && !authorities.isEmpty()) {
            for (GrantedAuthority authority : authorities) {

                String auth = authority.getAuthority();

                if (auth.startsWith("ROLE_")) {
                    role = auth.toUpperCase(); // normalize to ROLE_ADMIN etc.
                    break;
                } else {
                    role = auth;
                }
            }
        }
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(jwtSecret, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        System.out.println("In extracting username");

        return extractClaims(token).getSubject();
    }

    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(jwtSecret)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String username, UserDetails userDetails, String token) {

        return username.equalsIgnoreCase(userDetails.getUsername().toLowerCase()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        System.out.println("isTokenExpired...");
        return extractClaims(token).getExpiration().before(new Date());
    }
}
