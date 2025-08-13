package com.woozuda.api._1_auth.api.exhandler;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.response.ApiResponse;
import com.woozuda.api._1_auth.api.AuthController;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpHeaders.SET_COOKIE;

@RestControllerAdvice(assignableTypes = AuthController.class)
public class AuthExceptionHandler {

    public static final String REFRESH_COOKIE = "RefreshToken"; //TODO 상수화(global 패키지 하위에)

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthException(BusinessException e) {
        ResponseCookie delCookie = ResponseCookie.from(REFRESH_COOKIE, "")
                .httpOnly(true)
                .secure(true)
                .path("/token/refresh") // /token/refresh 엔드포인트로 요청을 보낼 때만 해당 쿠키를 붙이도록 (리프레시 토큰 쿠기의 전송 범위 최소화)
                .maxAge(0)
                .build();

        return ResponseEntity
                .status(e.getErrorCode().getHttpStatus())
                .header(SET_COOKIE, delCookie.toString())
                .body(ApiResponse.error(e.getErrorCode()));
    }



}
