package com.baobab.sdlc.web.controllers.impl;

import com.baobab.sdlc.data.entities.AppUser;
import com.baobab.sdlc.data.entities.ExpiredToken;
import com.baobab.sdlc.security.services.IExpiredTokenService;
import com.baobab.sdlc.security.services.ISecurityService;
import com.baobab.sdlc.security.services.IUserService;
import com.baobab.sdlc.web.controllers.IUserRestController;
import com.baobab.sdlc.web.dtos.RestResponseDto;
import com.baobab.sdlc.web.dtos.TokenResponseDto;
import com.baobab.sdlc.web.dtos.UserCreationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UserRestControllerImpl implements IUserRestController {
    private final ISecurityService securityService;
    private final IUserService service;
    private final IExpiredTokenService expiredTokenService;

    @Override
    public ResponseEntity<?> save(UserCreationDto user) {

        AppUser appUser = securityService.saveUser(user);
        Map<Object,Object> response = RestResponseDto.response(null, HttpStatus.CONFLICT);
        if (appUser != null) {
            response = RestResponseDto.response(null, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> findAll() {
        List<AppUser>appUsers=service.findAll();
        System.out.println("la size"+appUsers.size());
        Map<Object,Object>response=RestResponseDto.response(appUsers,HttpStatus.OK);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> logout(TokenResponseDto token) {
        ExpiredToken expiredToken= expiredTokenService.blacklistToken(token.getToken());

        return new ResponseEntity<>(RestResponseDto.response(expiredToken, HttpStatus.CREATED),HttpStatus.OK);
    }
}
