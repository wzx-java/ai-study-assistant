package com.wzx.aistudy.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;


@Component
public class JwtUtils {


    private final SecretKey secretKey;


    private final long expiration;


    public JwtUtils(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiration) {


        this.secretKey =
                Keys.hmacShaKeyFor(
                        secret.getBytes(StandardCharsets.UTF_8)
                );


        this.expiration = expiration;

    }



    /**
     * 生成Token
     */
    public String generateToken(
            Long userId,
            String username) {


        return Jwts.builder()

                .claim("userId", userId)

                .claim("username", username)

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + expiration
                        )
                )

                .signWith(secretKey)

                .compact();

    }



    /**
     * 解析Token
     */
    public Claims parseToken(String token) {


        return Jwts.parserBuilder()

                .setSigningKey(secretKey)

                .build()

                .parseClaimsJws(token)

                .getBody();

    }

}
