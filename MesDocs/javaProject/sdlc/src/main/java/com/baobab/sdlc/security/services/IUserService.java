package com.baobab.sdlc.security.services;


import com.baobab.sdlc.data.entities.AppUser;
import com.baobab.sdlc.web.dtos.LoginRequestDto;
import com.baobab.sdlc.web.dtos.TokenResponseDto;

import java.util.List;

public interface IUserService {

    AppUser findUserByLogin(String email);

    TokenResponseDto login(LoginRequestDto user);


    List<AppUser> findAll();
}
