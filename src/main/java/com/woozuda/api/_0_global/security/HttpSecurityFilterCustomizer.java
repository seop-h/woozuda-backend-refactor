package com.woozuda.api._0_global.security;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@FunctionalInterface
public interface HttpSecurityFilterCustomizer {

    void customize(HttpSecurity http);

}
