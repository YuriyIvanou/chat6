package com.example.chat6.security;

import com.example.chat6.config.properties.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Сервис для генерации и валидации JWT
 * класс, который будет создавать токены при логине и проверять их при каждом запросе.
 */
@Service

public class JwtService {

    private final SecretKey secretKey;
    private final long expirationMs;

    public JwtService(JwtProperties jwtProperties) {
        this.expirationMs = jwtProperties.getExpirationMs();
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtProperties.getBase64Key()));
    }

    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .header()
                .type("JWT")
                .and()
                .subject(userDetails.getUsername())//Устанавливает поле sub  имя пользователя, его ID или email
                .issuedAt(new Date()) //Устанавливает поле iat (issued at) — точное время и дату создания токена
                .expiration(new Date(System.currentTimeMillis() + expirationMs)) //Устанавливает поле exp
                .signWith(secretKey)
                .compact();//Финальный шаг. Собирает все данные, сериализует их в JSON, кодирует в Base64URL,
        // объединяет через точку (header.payload.signature)
    }

    //Разбирает токен, проверяет его подпись и достаёт из него все claims (payload)
    //Если подпись не совпадает или формат токена неправильный - выбрасывает исключение
    //ЭТО ЕДИНСТВЕННОЕ МЕСТО ГДЕ ПРОИСХОДИТ КРИПТОГРАФИЧЕСКАЯ ПРОВЕРКА ТОКЕНА

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();  // Извлечение полезной нагрузки
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    //Достаёт username из claim'а токена (claim "sub" -> subject)
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
