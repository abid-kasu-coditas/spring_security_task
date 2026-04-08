package com.example.security_task.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
 import org.springframework.stereotype.Service;
 import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtTokenService {

    private static final String SECRET_KEY= "my_secret_kayasfdasfadsfjakmasdfasdfadsfadsfasdfasdf";
    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()* 60* 1000))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}

