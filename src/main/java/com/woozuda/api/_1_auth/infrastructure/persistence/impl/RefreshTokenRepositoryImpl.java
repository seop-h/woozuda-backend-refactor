package com.woozuda.api._1_auth.infrastructure.persistence.impl;

import com.woozuda.api._1_auth.domain.model.RefreshToken;
import com.woozuda.api._1_auth.domain.repository.RefreshTokenRepository;
import com.woozuda.api._1_auth.infrastructure.persistence.RefreshTokenJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RefreshTokenRepositoryImpl implements RefreshTokenRepository {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;

    @Override
    public void save(RefreshToken refreshToken) {
        refreshTokenJpaRepository.save(refreshToken);
    }

    @Override
    public void saveAll(List<RefreshToken> refreshTokens) {
        refreshTokenJpaRepository.saveAll(refreshTokens);
    }

    @Override
    public Optional<RefreshToken> findByTokenHash(String tokenHash) {
        return refreshTokenJpaRepository.findByTokenHash(tokenHash);
    }

    @Override
    public List<RefreshToken> findNotRevoked(String familyId) {
        return refreshTokenJpaRepository.findAllByFamilyIdAndRevokedAtNull(familyId);
    }
}
