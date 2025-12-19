package com.example.firstSpringProject.SecurityConfig;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private static final String SecretKey = "ags669gf6b9csz6fd684df65g4d8fb9bfg43f5g4f6g5fg8f6g7g484fb65f14g8dg6gv498fd7g";
    private static final long Access_Token_Expiration_Time = 15 * 60 * 1000; // 15 min time to expire
    private static final long Refresh_Token_Expiration_Time = 48 * 60 * 60 * 1000; // 48 hours time to expire

    //    Token Generate
    public String generateToken(String username, boolean isTokenAccess) {
        long expiration = isTokenAccess ? Access_Token_Expiration_Time : Refresh_Token_Expiration_Time;
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(Keys.hmacShaKeyFor(SecretKey.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                .compact()
                ;
    }

    public String getUsernamefromToken(String Token) {
        return Jwts.parser().setSigningKey(SecretKey.getBytes())
                .build()
                .parseClaimsJws(Token)
                .getBody().getSubject();
    }

    public Boolean isValidateToken(String Token) {
        try {
            Jwts.parser().setSigningKey(SecretKey.getBytes())
                    .build().parseClaimsJws(Token);
        } catch (JwtException ex) {
            return false;
        }
        return true;
    }



}
