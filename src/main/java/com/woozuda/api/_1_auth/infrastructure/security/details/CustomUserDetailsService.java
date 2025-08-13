package com.woozuda.api._1_auth.infrastructure.security.details;

import com.woozuda.api._1_auth.domain.model.Account;
import com.woozuda.api._1_auth.application.service.LoadAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final LoadAccountService loadAccountService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = loadAccountService.loadByUsername(username);
        return CustomUserDetails.from(account);
    }
}
