package com.woozuda.api._1_auth.application.service;

import com.woozuda.api._1_auth.domain.model.RefreshToken;
import com.woozuda.api._1_auth.domain.repository.RefreshTokenRepository;
import com.woozuda.api._1_auth.exception.InvalidRefreshTokenException;
import com.woozuda.api._1_auth.exception.RefreshTokenExpirationException;
import com.woozuda.api._1_auth.exception.RefreshTokenReuseException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenProvider refreshTokenProvider;

    @Value("${spring.auth.refresh-ttl}")
    private long refreshTtlSeconds;

    public String issueNew(String username) {
        String raw = refreshTokenProvider.issue();
        String hash = refreshTokenProvider.encrypt(raw);
        String familyId = UUID.randomUUID().toString();
        LocalDateTime now = LocalDateTime.now();

        RefreshToken refreshToken = RefreshToken.of(hash, familyId, username, now, now.plusSeconds(refreshTtlSeconds));

        refreshTokenRepository.save(refreshToken);
        return raw; //클라이언트에는 raw만 제공
    }

    public String rotate(String raw) {
        String hash = refreshTokenProvider.encrypt(raw);
        RefreshToken currentToken = refreshTokenRepository.findByTokenHash(hash)
                .orElseThrow(InvalidRefreshTokenException::new);

        if (currentToken.isExpired()) {
            currentToken.revoke();
            refreshTokenRepository.save(currentToken);
            throw new RefreshTokenExpirationException();
        }

        // 이미 회전/폐기된 토큰으로 다시 오면 -> 재사용 공격
        if (currentToken.getReplacedByTokenHash() != null || currentToken.getRevokedAt() != null) {
            revokeFamily(currentToken.getFamilyId());
            throw new RefreshTokenReuseException();
        }

        // 새 토큰 발급
        String newRaw = refreshTokenProvider.issue();
        String newHash = refreshTokenProvider.encrypt(newRaw);
        LocalDateTime now = LocalDateTime.now();

        RefreshToken newToken = RefreshToken.of(newHash, currentToken.getFamilyId(), currentToken.getUsername(), now, now.plusSeconds(refreshTtlSeconds));
        refreshTokenRepository.save(newToken);

        currentToken.markReplacedBy(newHash);
        return newRaw;
    }

    public void revoke(String raw) {
        refreshTokenRepository.findByTokenHash(refreshTokenProvider.encrypt(raw))
                .ifPresent(RefreshToken::revoke);
    }

    @Transactional(readOnly = true)
    public String findUsernameByRaw(String raw) {
        return refreshTokenRepository.findByTokenHash(refreshTokenProvider.encrypt(raw))
                .map(RefreshToken::getUsername)
                .orElseThrow(InvalidRefreshTokenException::new);
    }

    public void revokeFamily(String familyId) {
        List<RefreshToken> list = refreshTokenRepository.findNotRevoked(familyId);
        list.forEach(RefreshToken::revoke);
        refreshTokenRepository.saveAll(list);
    }

}
