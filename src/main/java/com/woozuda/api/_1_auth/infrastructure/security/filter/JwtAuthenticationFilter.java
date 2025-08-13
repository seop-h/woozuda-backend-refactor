package com.woozuda.api._1_auth.infrastructure.security.filter;

import com.woozuda.api._1_auth.application.service.AccessTokenProvider;
import com.woozuda.api._1_auth.application.service.LoadAccountService;
import com.woozuda.api._1_auth.domain.model.Account;
import com.woozuda.api._1_auth.domain.model.TokenClaims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static com.woozuda.api._0_global.common.constant.SecurityConst.AUTHORIZATION_HEADER;
import static com.woozuda.api._0_global.common.constant.SecurityConst.BEARER_PREFIX;
import static com.woozuda.api._0_global.common.constant.SecurityConst.WHITELIST;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final AccessTokenProvider accessTokenProvider;
    private final LoadAccountService loadAccountService;

    /*
    매 요청마다 JWT 정보로부터 DB 조회
    TODO LoadAccountService 뒤에 캐시(30~60 TTL)를 둘지 고민
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //화이트리스트 엔드포인트인 경우 해당 필터 스킵
        if (isPermittedUrl(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = resolveBearerToken(request);

        if (token != null) {
            TokenClaims claims = accessTokenProvider.parse(token);
            if (!claims.isExpired()) {
                Account account = loadAccountService.loadByUsername(claims.subject());
                Authentication auth = UsernamePasswordAuthenticationToken.authenticated(
                        account, null, List.of(new SimpleGrantedAuthority(account.role())));
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean isPermittedUrl(String requestUri) {
        return Arrays.asList(WHITELIST).contains(requestUri);
    }

    private String resolveBearerToken(HttpServletRequest request) {
        String auth = request.getHeader(AUTHORIZATION_HEADER);
        if (auth == null || !auth.startsWith(BEARER_PREFIX)) return null;
        return auth.split(" ")[1];
    }
}
