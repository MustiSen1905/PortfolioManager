package com.money.portfolio_manager.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    // WICHTIG: In Produktion diesen Key aus den Environment-Variables laden!
    // Der Key muss für HS256 mindestens 256-bit (32 Zeichen) lang sein.
    private final String SECRET_STRING = "mein_super_geheimer_und_sehr_langer_schluessel_123456";
    private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));

    // Token Gültigkeit: 10 Stunden
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 10;

    // 1. Benutzernamen aus dem Token extrahieren
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 2. Ablaufdatum extrahieren
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()           // parserBuilder statt parser
                .setSigningKey(SECRET_KEY)    // setSigningKey statt verifyWith
                .build()
                .parseClaimsJws(token)        // parseClaimsJws statt parseSignedClaims
                .getBody();                   // getBody statt getPayload
    }

    // 3. Prüfen, ob das Token abgelaufen ist
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // 4. Token generieren
    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, username);
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)            // setClaims statt claims
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY)         // In 0.11.x meist signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // 5. Token validieren
    public Boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }
}