package com.woozuda.api._2_user.domain.service;

import com.woozuda.api._2_user.domain.repository.UserRepository;
import com.woozuda.api._2_user.exception.DuplicateNicknameException;
import com.woozuda.api._2_user.exception.DuplicateUsernameException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserValidator {

    private final UserRepository userRepository;

    public void validateCreation(String username, String nickname) {
        if (userRepository.existsByUsername(username)) {
            throw new DuplicateUsernameException(username);
        }
        if (userRepository.existsByNickname(nickname)) {
            throw new DuplicateNicknameException(nickname);
        }
    }

}
