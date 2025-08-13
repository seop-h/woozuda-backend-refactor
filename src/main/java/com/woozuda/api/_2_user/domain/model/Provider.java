package com.woozuda.api._2_user.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Provider {

    KAKAO("kakao"),
    NAVER("naver"),
    GOOGLE("google"),
    LOCAL("local");

    private final String name;

}
