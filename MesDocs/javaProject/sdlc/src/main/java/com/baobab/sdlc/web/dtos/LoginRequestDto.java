package com.baobab.sdlc.web.dtos;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String login;
    private String password;
}
