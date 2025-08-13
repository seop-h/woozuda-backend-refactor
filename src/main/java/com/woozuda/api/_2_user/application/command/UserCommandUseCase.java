package com.woozuda.api._2_user.application.command;

import com.woozuda.api._2_user.application.dto.CreateUserCommand;
import com.woozuda.api._2_user.domain.model.User;
import com.woozuda.api._2_user.domain.repository.UserRepository;
import com.woozuda.api._2_user.domain.service.UserValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandUseCase {

    private final UserRepository userRepository;
    private final UserValidator userValidator;
    private final BCryptPasswordEncoder encoder;

    public void createUser(CreateUserCommand command) {
        //검증
        userValidator.validateCreation(command.username(), command.nickname());

        //사용자 생성
        User user = User.createLocalUser(
                command.username(),
                command.password(),
                command.nickname(),
                encoder
        );

        //저장
        userRepository.save(user);
    }

}
