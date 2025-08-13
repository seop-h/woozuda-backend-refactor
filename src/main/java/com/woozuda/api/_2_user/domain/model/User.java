package com.woozuda.api._2_user.domain.model;

import com.woozuda.api._0_global.common.entity.BaseTimeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@Entity
@Table(name = "woozuda_user")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(name = "ai_type", nullable = false)
    private AiType aiType;

    //알람 on off
    @Column(nullable = false)
    private Boolean alarm;

    //닉네임
    @Column
    private String nickname;

    //가입 경로
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Provider provider;

    @Builder(access = AccessLevel.PRIVATE)
    private User(Long id, String username, String password, Role role, AiType aiType, Boolean alarm, String nickname, Provider provider) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.aiType = aiType;
        this.alarm = alarm;
        this.nickname = nickname;
        this.provider = provider;
    }

    public static User createLocalUser(String username, String password, String nickname, PasswordEncoder encoder) {
        return User.builder()
                .username(username).password(encoder.encode(password)).nickname(nickname)
                .role(Role.ROLE_USER).aiType(AiType.PICTURE_NOVEL).alarm(true).provider(Provider.LOCAL)
                .build();
    }

    public static User createOAuthUser(String username, String nickname, Provider provider) {
        return User.builder()
                .username(username).nickname(nickname).provider(provider)
                .role(Role.ROLE_USER).aiType(AiType.PICTURE_NOVEL).alarm(true)
                .build();
    }

}
