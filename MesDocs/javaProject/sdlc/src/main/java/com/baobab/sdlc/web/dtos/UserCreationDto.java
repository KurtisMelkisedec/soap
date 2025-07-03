package com.baobab.sdlc.web.dtos;

import com.baobab.sdlc.data.entities.AppUser;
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

    static UserCreationDto toDto(AppUser user){
        return new UserCreationDto(

        );
    }
}
