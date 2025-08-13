package com.woozuda.api._2_user.application.dto;

public record CreateUserCommand(
        String username,
        String password,
        String nickname
) { }
