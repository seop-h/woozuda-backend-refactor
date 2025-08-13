package com.woozuda.api._1_auth.application.service;

public interface RefreshTokenProvider {

    String issue();

    String encrypt(String raw);

}
