package com.baobab.sdlc.web.dtos;

import lombok.Data;

@Data
public class UserCreationDto {
    private Long id;
    private String login;
    private String password;
    private String fullName;
    private String role;
    private String poste;
    private String locality;
}
