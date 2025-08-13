package com.woozuda.api._1_auth.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
TODO 유효하지 않은 토큰을 일괄 삭제하는 스케줄러 구현
 */
@Entity
@Table(name = "refresh_token")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SHA-256 hex
    @Column(nullable = false, unique = true, length = 64)
    private String tokenHash;

    // 회전 계보 식별자
    @Column(nullable = false, length = 64)
    private String familyId;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    // 명시적 폐기 시각
    private LocalDateTime revokedAt;

    // 회전으로 교체된 다음 토큰
    @Column(length = 64)
    private String replacedByTokenHash;

    @Builder(access = AccessLevel.PRIVATE)
    private RefreshToken(Long id, String tokenHash, String familyId, String username, LocalDateTime issuedAt, LocalDateTime expiresAt, LocalDateTime revokedAt, String replacedByTokenHash) {
        this.id = id;
        this.tokenHash = tokenHash;
        this.familyId = familyId;
        this.username = username;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
        this.revokedAt = revokedAt;
        this.replacedByTokenHash = replacedByTokenHash;
    }

    public static RefreshToken of(String tokenHash, String familyId, String username, LocalDateTime issuedAt, LocalDateTime expiresAt) {
        return RefreshToken.builder()
                .tokenHash(tokenHash)
                .familyId(familyId)
                .username(username)
                .issuedAt(issuedAt)
                .expiresAt(expiresAt)
                .build();
    }

    public boolean isExpired() {
        return expiresAt.isBefore(LocalDateTime.now());
    }

    public boolean isActive() {
        return revokedAt == null && !isExpired();
    }

    public void revoke() {
        this.revokedAt = LocalDateTime.now();
    }

    public void markReplacedBy(String newHash) {
        this.replacedByTokenHash = newHash;
        revoke();
    }
}
