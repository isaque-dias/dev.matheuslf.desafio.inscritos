package dev.matheuslf.desafio.inscritos.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET = "umaChaveSecretaTesteQueTemPeloMenos32Bytes!";
    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hora
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes());


    public static String generateToken(String subject){
        String token = Jwts.builder()
                .subject(subject)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(KEY)
                .compact();
        
        System.out.println("JwtUtil: Token generated for subject: " + subject);
        return token;
    }


    public static boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(KEY)
                    .build()
                    .parseSignedClaims(token);
            System.out.println("JwtUtil: Valid token");
            return true;
        } catch (Exception e) {
            System.out.println("JwtUtil: invalid token - " + e.getMessage());
            return false;
        }
    }


    public static String getSubject(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        
        System.out.println("JwtUtil: Subject extracted: " + claims.getSubject());
        return claims.getSubject();
    }

}
