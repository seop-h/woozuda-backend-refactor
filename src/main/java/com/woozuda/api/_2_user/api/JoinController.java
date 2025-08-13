package com.woozuda.api._2_user.api;

import com.woozuda.api._0_global.common.response.ApiResponse;
import com.woozuda.api._2_user.api.dto.request.JoinLocalRequest;
import com.woozuda.api._2_user.api.mapper.UserMapper;
import com.woozuda.api._2_user.application.JoinFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class JoinController {

    private final JoinFacade joinFacade;
    private final UserMapper userMapper;

    @PostMapping("/join")
    public ResponseEntity<ApiResponse<Void>> join(@RequestBody @Valid JoinLocalRequest joinDto) {
        joinFacade.join(userMapper.toCreateUserCommand(joinDto));
        return ResponseEntity.ok(ApiResponse.success());
    }

}
