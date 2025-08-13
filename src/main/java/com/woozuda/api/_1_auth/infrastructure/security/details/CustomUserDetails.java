package com.woozuda.api._1_auth.infrastructure.security.details;

import com.woozuda.api._1_auth.domain.model.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final String username;
    private final String password;
    private final GrantedAuthority authority;

    public static CustomUserDetails from(Account account) {
        return new CustomUserDetails(account.username(), account.passwordHash(), new SimpleGrantedAuthority(account.role()));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(authority);
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

}
