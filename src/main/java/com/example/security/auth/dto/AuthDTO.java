package com.example.security.auth.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class AuthDTO {

    private String name;

    private String nickname;

    private String password;

    private String verify;
}
