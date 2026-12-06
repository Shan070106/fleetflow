package com.example.fleetflow.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JWTService {

    private final SecretKey key;
    private final long expTime;

    public JWTService(
        @Value("${jwt.secret}") String secret, 
        @Value("${jwt.expiration}") long expTime){

        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expTime = expTime;
    }
    
    private Claims extractAllClaims(String token){
        return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
    }

    public String generateToken(UserDetails userDetails){
        Date iat = new Date();
        Date exp = new Date(iat.getTime() + expTime);

        List<String> authorities = userDetails.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList();


        JwtBuilder tokenBuilder = Jwts.builder();
        String token = tokenBuilder.subject(userDetails.getUsername())
                .claim("authorities", authorities)
                .issuedAt(iat)
                .expiration(exp)
                .signWith(key)
                .compact();

        return token;
    }

    public String extractUser(String token){
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        try {
            Claims claims = extractAllClaims(token);

            String username = claims.getSubject();
            Date expiration = claims.getExpiration();

            return 
                username.equals(userDetails.getUsername()) &&
                expiration.after(new Date());

        } catch (JwtException e) {
            return false;
        }
    }

    public Date extractExpiration(String token){
        return extractAllClaims(token).getExpiration();
    }
}
