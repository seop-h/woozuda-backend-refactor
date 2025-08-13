package com.woozuda.api._1_auth.exception;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;

public class LoginFailureException extends BusinessException {

    public LoginFailureException() {
        super(ErrorCode.LOGIN_FAILURE, "Login failed");
    }
}
