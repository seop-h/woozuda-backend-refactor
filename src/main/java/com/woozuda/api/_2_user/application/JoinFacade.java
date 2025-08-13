package com.woozuda.api._2_user.application;

import com.woozuda.api._2_user.application.command.UserCommandUseCase;
import com.woozuda.api._2_user.application.dto.CreateUserCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class JoinFacade {

    private final UserCommandUseCase userCommandUseCase;

    public void join(CreateUserCommand command) {
        userCommandUseCase.createUser(command);
        //TODO 숏링크 제작
    }

}
