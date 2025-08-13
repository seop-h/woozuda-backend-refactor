package com.woozuda.api._1_auth.application.service;

import com.woozuda.api._1_auth.domain.model.TokenClaims;

public interface AccessTokenProvider {

    String issue(String username);

    TokenClaims parse(String token);

}
