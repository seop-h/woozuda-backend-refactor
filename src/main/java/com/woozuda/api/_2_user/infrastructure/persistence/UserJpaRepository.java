package com.woozuda.api._2_user.infrastructure.persistence;

import com.woozuda.api._2_user.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<User, Long> {

    Boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    Boolean existsByNickname(String nickname);

}
