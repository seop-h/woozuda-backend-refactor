package com.woozuda.api._2_user.infrastructure.auth;

import com.woozuda.api._1_auth.domain.model.Account;
import com.woozuda.api._1_auth.application.service.LoadAccountService;
import com.woozuda.api._2_user.domain.model.User;
import com.woozuda.api._2_user.domain.repository.UserRepository;
import com.woozuda.api._2_user.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoadAccountServiceImpl implements LoadAccountService {

    private final UserRepository userRepository;

    @Override
    public Account loadByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(UserNotFoundException::new);
        return toAccount(user);
    }

    private Account toAccount(User user) {
        return new Account(user.getId(), user.getUsername(), user.getPassword(), user.getRole().name());
    }
}
