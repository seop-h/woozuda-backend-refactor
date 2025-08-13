package com.woozuda.api._1_auth.infrastructure.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.woozuda.api._0_global.common.response.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static com.woozuda.api._0_global.common.exception.ErrorCode.LOGIN_FAILURE;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Component
public class LoginFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        response.setStatus(LOGIN_FAILURE.getHttpStatus().value());
        response.setCharacterEncoding(UTF_8.name());
        response.setContentType(APPLICATION_JSON_VALUE);

        ApiResponse<Void> responseBody = ApiResponse.error(LOGIN_FAILURE);
        new ObjectMapper().writeValue(response.getOutputStream(), responseBody);
    }
}
