package com.woozuda.api._1_auth.infrastructure.security.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

/*
해당 클래스를 스프링 빈으로 등록하면 순환참조 문제가 발생함:
LoginFilter -> AuthenticationManager -> SecurityConfig -> AuthSecurityCustomizer -> LoginFilter
그래서 AuthSecurityCustomizer 에서 직접 LoginFilter 인스턴스를 생성
*/
@RequiredArgsConstructor
public class LoginFilter extends UsernamePasswordAuthenticationFilter {

    private final AuthenticationManager authenticationManager;

    //로그인 시도 시
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
        LoginForm loginForm = extractUsernamePassword(request);

        //TODO 권한(authorities) 처리 추가
        //스프링 시큐리티에서 username과 password를 검증하기 위해서는 token에 담아야 함
        UsernamePasswordAuthenticationToken authToken = UsernamePasswordAuthenticationToken.unauthenticated(loginForm.username(), loginForm.password());
        setDetails(request, authToken);

        //검증을 위해 AuthenticationManager로 token 전달
        //authenticate() -> AuthenticationManager -> UserDetailService
        return authenticationManager.authenticate(authToken);
    }

    private LoginForm extractUsernamePassword(HttpServletRequest request) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(request.getInputStream(), LoginForm.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    record LoginForm(
            String username,
            String password
    ) { }

}
