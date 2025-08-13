package com.woozuda.api._1_auth.domain.model;

import java.util.Date;

public record TokenClaims(
        String subject,
        Date issuedAt,
        Date expiresAt
) {
    public static TokenClaims of(String subject, Date issuedAt, Date expiresAt) {
        return new TokenClaims(subject, issuedAt, expiresAt);
    }

    public Boolean isExpired() {
        return this.expiresAt.before(new Date());
    }
}
