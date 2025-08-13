package com.woozuda.api._1_auth.infrastructure.security;

import com.woozuda.api._0_global.security.HttpSecurityFilterCustomizer;
import com.woozuda.api._1_auth.infrastructure.security.filter.JwtAuthenticationFilter;
import com.woozuda.api._1_auth.infrastructure.security.filter.LoginFilter;
import com.woozuda.api._1_auth.infrastructure.security.handler.LoginFailureHandler;
import com.woozuda.api._1_auth.infrastructure.security.handler.LoginSuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

/*
필터 커스터마이즈를 SecurityConfig 에서 하지 않고 AuthSecurityCustomizer 에서 하는 이유
- SecurityConfig 처럼 global 패키지 내부에 위치한 모듈은 다른 어떤 도메인에도 의존하지 않도록 하기 위해서
 */
@Component
@RequiredArgsConstructor
public class AuthSecurityCustomizer implements HttpSecurityFilterCustomizer {

    //LoginFilter 관련
    private final AuthenticationManager authenticationManager;
    private final LoginFailureHandler loginFailureHandler;
    private final LoginSuccessHandler loginSuccessHandler;

    //JwtAuthenticationFilter
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Override
    public void customize(HttpSecurity http) {
        LoginFilter loginFilter = new LoginFilter(authenticationManager);
        loginFilter.setAuthenticationFailureHandler(loginFailureHandler);
        loginFilter.setAuthenticationSuccessHandler(loginSuccessHandler);

        http
                .addFilterAt(loginFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
    }
}
