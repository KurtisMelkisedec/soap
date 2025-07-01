package com.baobab.sdlc.security.services;

import com.baobab.sdlc.data.entities.AppRole;
import com.baobab.sdlc.data.entities.AppUser;
import com.baobab.sdlc.web.dtos.UserCreationDto;

public interface ISecurityService {
    AppUser findUserByLogin(String email);

    AppUser saveUser(UserCreationDto user);

    AppRole saveRole(String roleName);

    void addRoleToUser(String roleName,String login);





}
