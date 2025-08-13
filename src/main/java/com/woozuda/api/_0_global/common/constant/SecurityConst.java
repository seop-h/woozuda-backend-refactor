package com.woozuda.api._0_global.common.constant;

public class SecurityConst {

    public static final String[] WHITELIST = {
            "/", "/join", "/login", "/token/refresh", "/error", "/favicon.ico",
            "/account/sample/alluser", "/api/shortlink/note/**", "/api/shortlink/ai/**", "/api/diary/no-auth/**", "/api/note/shared/**",
            "/actuator/**", "/health"
    };
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String REFRESH_TOKEN_COOKIE_NAME = "RefreshToken";

}
