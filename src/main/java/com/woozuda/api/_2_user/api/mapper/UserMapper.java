package com.woozuda.api._2_user.api.mapper;

import com.woozuda.api._2_user.api.dto.request.JoinLocalRequest;
import com.woozuda.api._2_user.application.dto.CreateUserCommand;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    CreateUserCommand toCreateUserCommand(JoinLocalRequest joinLocalRequest);

}
