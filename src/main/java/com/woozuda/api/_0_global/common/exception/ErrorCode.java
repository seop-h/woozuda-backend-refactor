package com.woozuda.api._0_global.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // Common
    INVALID_INPUT_VALUE(BAD_REQUEST, "C001", "잘못된 입력값입니다."),

    //Auth
    LOGIN_FAILURE(UNAUTHORIZED, "A001", "로그인에 실패했습니다."),
    INVALID_REFRESH_TOKEN(UNAUTHORIZED, "A002", "리프레시 토큰이 유효하지 않습니다."),
    REFRESH_COOKIE_NOT_FOUND(UNAUTHORIZED, "A003", "응답 쿠키에 리프레시 토큰이 존재하지 않습니다."),

    // User
    USER_NOT_FOUND(NOT_FOUND, "U001", "사용자를 찾을 수 없습니다."),
    DUPLICATE_USERNAME(CONFLICT, "U002", "이미 사용중인 이메일입니다."),
    DUPLICATE_NICKNAME(CONFLICT, "U003", "이미 사용중인 닉네임입니다.");

    // Diary

    // Tag

    // Note

    // Question

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

}

/*
// Common
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "잘못된 입력값입니다"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C002", "지원하지 않는 HTTP 메서드입니다"),
    ENTITY_NOT_FOUND(HttpStatus.NOT_FOUND, "C003", "엔티티를 찾을 수 없습니다"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C004", "서버 오류가 발생했습니다"),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "C005", "잘못된 타입의 값입니다"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "C006", "접근이 거부되었습니다"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "C007", "인증이 필요합니다"),

    // User
    DUPLICATE_USERNAME(HttpStatus.CONFLICT, "U002", "이미 사용중인 사용자명입니다"),
    INVALID_PASSWORD(HttpStatus.BAD_REQUEST, "U003", "비밀번호가 일치하지 않습니다"),

    // Diary
    DIARY_NOT_FOUND(HttpStatus.NOT_FOUND, "D001", "일기를 찾을 수 없습니다"),
    DIARY_ACCESS_DENIED(HttpStatus.FORBIDDEN, "D002", "일기에 접근할 권한이 없습니다"),
    DIARY_LIMIT_EXCEEDED(HttpStatus.BAD_REQUEST, "D003", "일기 생성 제한을 초과했습니다"),

    // Note
    NOTE_NOT_FOUND(HttpStatus.NOT_FOUND, "N001", "노트를 찾을 수 없습니다"),
    NOTE_CONTENT_TOO_LONG(HttpStatus.BAD_REQUEST, "N002", "노트 내용이 너무 깁니다"),
    INVALID_NOTE_TYPE(HttpStatus.BAD_REQUEST, "N003", "잘못된 노트 타입입니다"),
    NOTE_LIMIT_EXCEEDED(HttpStatus.BAD_REQUEST, "N004", "노트 생성 제한을 초과했습니다"),

    // Tag
    TAG_NOT_FOUND(HttpStatus.NOT_FOUND, "T001", "태그를 찾을 수 없습니다"),
    DUPLICATE_TAG(HttpStatus.CONFLICT, "T002", "이미 존재하는 태그입니다"),
    TAG_LIMIT_EXCEEDED(HttpStatus.BAD_REQUEST, "T003", "태그 개수 제한을 초과했습니다"),

    // Question
    QUESTION_NOT_FOUND(HttpStatus.NOT_FOUND, "Q001", "질문을 찾을 수 없습니다"),
    QUESTION_ALREADY_ANSWERED(HttpStatus.BAD_REQUEST, "Q002", "이미 답변한 질문입니다");
 */
