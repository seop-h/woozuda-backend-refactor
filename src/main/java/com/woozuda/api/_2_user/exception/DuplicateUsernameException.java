package com.woozuda.api._2_user.exception;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;

public class DuplicateUsernameException extends BusinessException {

    public DuplicateUsernameException(String username) {
        super(ErrorCode.DUPLICATE_USERNAME,
                String.format("Username already exists: %s", username));
    }

}
