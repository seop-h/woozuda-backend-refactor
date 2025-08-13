package com.woozuda.api._1_auth.api;

import com.woozuda.api._0_global.common.response.ApiResponse;
import com.woozuda.api._1_auth.api.dto.response.AccessTokenResponse;
import com.woozuda.api._1_auth.application.service.AccessTokenProvider;
import com.woozuda.api._1_auth.application.service.RefreshTokenService;
import com.woozuda.api._1_auth.exception.RefreshCookieNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.woozuda.api._0_global.common.constant.SecurityConst.REFRESH_TOKEN_COOKIE_NAME;
import static org.springframework.http.HttpHeaders.SET_COOKIE;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;
    private final AccessTokenProvider accessTokenProvider;

    @Value("${spring.auth.refresh-ttl}")
    private long refreshTtlSeconds;

    /*
    TODO 토큰 재발급 시 쿼리 4번 실행(rotate()에서 3번, findUsernameByRaw() 에서 한번)
         rotate()의 반환값을 dto 클래스로 해서 newRefreshRaw와 username을 같이 전달하도록 변경
     */
    @PostMapping("/token/refresh")
    public ResponseEntity<ApiResponse<AccessTokenResponse>> refresh(
            @CookieValue(name = REFRESH_TOKEN_COOKIE_NAME, required = false) String refreshRaw,
            HttpServletRequest request
    ) {
        if (refreshRaw == null) {
            throw new RefreshCookieNotFoundException();
        }

        String newRefreshRaw = refreshTokenService.rotate(refreshRaw);

        String username = refreshTokenService.findUsernameByRaw(refreshRaw);
        String accessToken = accessTokenProvider.issue(username);

        ResponseCookie cookie = ResponseCookie.from(REFRESH_TOKEN_COOKIE_NAME, newRefreshRaw)
                .httpOnly(true)
                .secure(true)
                .path(request.getRequestURI()) // /token/refresh 엔드포인트로 요청을 보낼 때만 해당 쿠키를 붙이도록 (리프레시 토큰 쿠기의 전송 범위 최소화)
                .maxAge(refreshTtlSeconds)
                .sameSite("None")
                .build();

        return ResponseEntity.ok()
                .header(SET_COOKIE, cookie.toString())
                .body(ApiResponse.success(AccessTokenResponse.of(accessToken)));
    }

}
