package com.woozuda.api._1_auth.exception;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;

public class InvalidRefreshTokenException extends BusinessException {

    public InvalidRefreshTokenException() {
        super(ErrorCode.INVALID_REFRESH_TOKEN, "invalid refresh token");
    }
}
