package com.woozuda.api._0_global.config;

import com.woozuda.api._0_global.common.constant.SecurityConst;
import com.woozuda.api._0_global.security.HttpSecurityFilterCustomizer;
import com.woozuda.api._1_auth.infrastructure.security.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           List<HttpSecurityFilterCustomizer> customizers) throws Exception {

        //1. csrf, form login, http basic 비활성화
        http
                .csrf(
                        auth -> auth.disable()
                )
                .formLogin(
                        auth -> auth.disable()
                )
                .httpBasic(
                        auth -> auth.disable()
                );

        //2. 경로별 인가 작업
        http
                .authorizeHttpRequests(
                        auth -> auth
                                .requestMatchers(SecurityConst.WHITELIST).permitAll()
                                .anyRequest().authenticated()
                );

        //3. 세션 설정
        http
                .sessionManagement(
                        session -> session
                                .sessionCreationPolicy(STATELESS)
                );

        //4. cors 설정
        http
                .cors(
                        cors -> cors
                        .configurationSource(corsConfigurationSource())
                );

        //5. 필터 커스터마이저 실행
        customizers.forEach(c -> c.customize(http));

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowCredentials(true);
        configuration.setAllowedOrigins(Arrays.asList("https://woozuda.swygbro.com","http://localhost:3000", "https://woozuda-test.vercel.app"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Content-Type", "Authorization", "Set-Cookie"));
        //configuration.setExposedHeaders(Arrays.asList(AUTHORIZATION, SET_COOKIE, "TemporaryAuth"));
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

}
