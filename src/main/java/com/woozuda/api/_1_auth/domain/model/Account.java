package com.woozuda.api._1_auth.domain.model;

public record Account(
        Long id,
        String username,
        String passwordHash,
        String role
) {

    public boolean hasRole(String role) {
        return this.role != null && this.role.equals(role);
    }

}
