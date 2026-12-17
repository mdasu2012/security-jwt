package com.example.catalog_service.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.config.annotation.rsocket.RSocketSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtil {

private  final long EXPIRATION_TIME= 1000*60*10;
private final String SECRET="my-super-secret-key-si-lonag-as long-124534534534$$$####@234234";
private  final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username){
        return   Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256).compact();
    }


    public Claims extractClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }



    public boolean validateToken(String username, UserDetails userDetails, String token) {

        //TODO CHECK if USERNAME is SAME AS username in userdetails
        //TODO check if token not expired
     return  username.equals(userDetails.getUsername()) && isTokenExpired(token);

    }

    private boolean isTokenExpired(String token){
        return extractClaims(token).getExpiration().after(new Date());
    }
}
