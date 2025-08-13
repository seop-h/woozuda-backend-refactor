package com.woozuda.api._0_global.common.exhandler;

import com.woozuda.api._0_global.common.exception.BusinessException;
import com.woozuda.api._0_global.common.exception.ErrorCode;
import com.woozuda.api._0_global.common.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.woozuda.api._0_global.common.exception.ErrorCode.INVALID_INPUT_VALUE;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //비즈니스 예외 처리
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException e) {
        return response(e.getErrorCode());
    }

    //Bean Validation 예외 처리
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(MethodArgumentNotValidException e) {
        return response(INVALID_INPUT_VALUE);
    }

    private ResponseEntity<ApiResponse<Void>> response(ErrorCode e) {
        return ResponseEntity
                .status(e.getHttpStatus())
                .body(ApiResponse.error(e));
    }
}
