package com.woozuda.api._1_auth.infrastructure.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.woozuda.api._0_global.common.response.ApiResponse;
import com.woozuda.api._1_auth.application.service.AccessTokenProvider;
import com.woozuda.api._1_auth.application.service.RefreshTokenService;
import com.woozuda.api._1_auth.infrastructure.security.details.CustomUserDetails;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static com.woozuda.api._0_global.common.constant.SecurityConst.REFRESH_TOKEN_COOKIE_NAME;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Component
@RequiredArgsConstructor
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final AccessTokenProvider accessTokenProvider;
    private final RefreshTokenService refreshTokenService;

    @Value("${spring.auth.refresh-ttl}")
    private long refreshTtlSeconds;

    //JWT 발급
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        String username = userDetails.getUsername();

        //access token 생성
        String accessToken = accessTokenProvider.issue(username);

        //refresh token 생성 및 쿠키 설정
        String refreshToken = refreshTokenService.issueNew(username);
        ResponseCookie refreshCookie = createRefreshCookie(refreshToken);
        response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());

        //access token을 response body로 전달
        response.setCharacterEncoding(UTF_8.name());
        response.setContentType(APPLICATION_JSON_VALUE);
        ApiResponse<LoginSuccessResponse> responseBody = ApiResponse.success(LoginSuccessResponse.of(accessToken));
        new ObjectMapper().writeValue(response.getOutputStream(), responseBody);
    }

    private ResponseCookie createRefreshCookie(String value) {
        return ResponseCookie.from(REFRESH_TOKEN_COOKIE_NAME, value)
                .httpOnly(true)
                .secure(true)
                .path("/token/refresh") // /token/refresh 엔드포인트로 요청을 보낼 때만 해당 쿠키를 붙이도록 (리프레시 토큰 쿠기의 전송 범위 최소화)
                .maxAge(refreshTtlSeconds)
                .sameSite("None")
                .build();
    }

    record LoginSuccessResponse(
            String accessToken
    ) {
        static LoginSuccessResponse of(String accessToken) {
            return new LoginSuccessResponse(accessToken);
        }
    }
}
