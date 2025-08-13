package com.woozuda.api._1_auth.exception;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;

public class RefreshCookieNotFoundException extends BusinessException {
    public RefreshCookieNotFoundException() {
        super(ErrorCode.REFRESH_COOKIE_NOT_FOUND, "refresh token not found in response cookie");
    }
}
