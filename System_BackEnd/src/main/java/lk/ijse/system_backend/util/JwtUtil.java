package lk.ijse.system_backend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secretKey}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    // ===============================
    // Generate Token
    // ===============================

    public String generateToken(String username, String role) {

        return Jwts.builder()
                .setSubject(username)
                .claim("role","ROLE_" + role)   // IMPORTANT FIX
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ===============================
    // Extract All Claims
    // ===============================

    private Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ===============================
    // Extract Username
    // ===============================

    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }

    // ===============================
    // Extract Role
    // ===============================

    public String extractRole(String token){
        return extractAllClaims(token).get("role",String.class);
    }

    // ===============================
    // Check Expiration
    // ===============================

    public boolean isTokenExpired(String token){
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    // ===============================
    // Validate Token
    // ===============================

    public boolean validateToken(String token){

        try{

            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);

            return !isTokenExpired(token);

        }catch(Exception e){

            System.out.println("JWT Error: " + e.getMessage());
            return false;

        }
    }

}