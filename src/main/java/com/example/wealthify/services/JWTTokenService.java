package com.example.wealthify.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

@Service
public class JWTTokenService {

    @Value("${jwt.secret}")
    public String secretKey;

//    public JWTTokenService(){
//        try {
//            KeyGenerator keygen = KeyGenerator.getInstance("HmacSHA256");
//            SecretKey key = keygen.generateKey();
//            secretKey = Base64.getEncoder().encodeToString(key.getEncoded());
//        } catch (NoSuchAlgorithmException e) {
//            throw new RuntimeException(e);
//        }
//    }


    public SecretKey getKey(){
        byte[] bytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    public String getJWTtoken(String email, Integer id) {
        Map<String,Object> claims = new HashMap<>();
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("email", email);

        claims.put("user", user);

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60 *60 *100))
                .and()
                .signWith(getKey())
                .compact();
    }


    public String extractEmail(String token) {
        return extractclaims(token , Claims::getSubject);
    }

    public Integer extractUserId(String token) {
        Claims claims = extractAllClaims(token);
        Object userObj = claims.get("user");
        if (userObj instanceof Map<?, ?> userMap) {
            Object idObj = userMap.get("id");
            if (idObj instanceof Number number) {
                return number.intValue();
            }
            if (idObj != null) {
                return Integer.parseInt(Objects.toString(idObj));
            }
        }
        return null;
    }

    public String extractUserEmail(String token) {
        Claims claims = extractAllClaims(token);
        Object userObj = claims.get("user");
        if (userObj instanceof Map<?, ?> userMap) {
            Object emailObj = userMap.get("email");
            if (emailObj != null) {
                return Objects.toString(emailObj);
            }
        }
        return null;
    }

    private <T> T extractclaims(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims (token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration (token). before (new Date());
    }

    private Date extractExpiration (String token) {
        return extractclaims(token, Claims::getExpiration);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractEmail(token);
        System.out.println("email: " + email + userDetails.getUsername());
        return ( email.equals(userDetails.getUsername()) && !isTokenExpired (token));
    }
}
