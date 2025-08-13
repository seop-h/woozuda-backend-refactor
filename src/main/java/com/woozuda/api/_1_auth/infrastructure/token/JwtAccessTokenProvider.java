package com.woozuda.api._1_auth.infrastructure.token;

import com.woozuda.api._1_auth.application.service.AccessTokenProvider;
import com.woozuda.api._1_auth.domain.model.TokenClaims;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Component
public class JwtAccessTokenProvider implements AccessTokenProvider {

    private final SecretKey secretKey;
    private final Long tokenTtlSeconds;

    public JwtAccessTokenProvider(
            @Value("${spring.jwt.secret}") String secret,
            @Value("${spring.jwt.access-ttl}") Long tokenTtlSeconds
    ) {
        this.secretKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), Jwts.SIG.HS256.key().build().getAlgorithm());
        this.tokenTtlSeconds = tokenTtlSeconds;
    }

    @Override
    public String issue(String username) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(tokenTtlSeconds);

        return Jwts.builder()
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .signWith(secretKey)
                .compact();
    }

    //TODO token 파싱 시 유효성 검사
    @Override
    public TokenClaims parse(String token) {
        Claims payload = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();

        return TokenClaims.of(
                payload.getSubject(),
                payload.getIssuedAt(),
                payload.getExpiration()
        );
    }
}
