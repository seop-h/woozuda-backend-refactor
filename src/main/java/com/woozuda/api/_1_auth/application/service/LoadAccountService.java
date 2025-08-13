package com.woozuda.api._1_auth.application.service;

import com.woozuda.api._1_auth.domain.model.Account;

public interface LoadAccountService {

    Account loadByUsername(String username);

}
