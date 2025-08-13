package com.woozuda.api._1_auth.exception;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;

public class RefreshTokenExpirationException extends BusinessException {

    public RefreshTokenExpirationException() {
        super(ErrorCode.INVALID_REFRESH_TOKEN, "refresh token expired");
    }
}
