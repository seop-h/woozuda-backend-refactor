package com.woozuda.api._1_auth.infrastructure.token;

import com.woozuda.api._1_auth.application.service.RefreshTokenProvider;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class OpaqueRefreshTokenProvider implements RefreshTokenProvider {

    private static final SecureRandom RNG = new SecureRandom();

    @Override
    public String issue() {
        byte[] buf = new byte[32]; // 256-bit
        RNG.nextBytes(buf);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf);
    }

    //원문 토큰을 SHA-256 해시(HEX 문자열)로 변환
    @Override
    public String encrypt(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] d = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(d.length * 2);
            for (byte b : d) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
