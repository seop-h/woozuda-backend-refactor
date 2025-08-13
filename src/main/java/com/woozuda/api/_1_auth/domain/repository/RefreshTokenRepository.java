package com.woozuda.api._1_auth.domain.repository;

import com.woozuda.api._1_auth.domain.model.RefreshToken;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository {

    void save(RefreshToken refreshToken);

    void saveAll(List<RefreshToken> refreshTokens);

    Optional<RefreshToken> findByTokenHash(String tokenHash);

    List<RefreshToken> findNotRevoked(String familyId);
}
