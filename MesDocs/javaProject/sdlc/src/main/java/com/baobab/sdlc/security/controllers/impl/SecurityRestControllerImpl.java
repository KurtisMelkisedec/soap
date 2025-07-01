package com.baobab.sdlc.security.controllers.impl;

import com.baobab.sdlc.security.controllers.ISecurityRestController;
import com.baobab.sdlc.security.services.IUserService;
import com.baobab.sdlc.web.dtos.LoginRequestDto;
import com.baobab.sdlc.web.dtos.RestResponseDto;
import com.baobab.sdlc.web.dtos.TokenResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class SecurityRestControllerImpl implements ISecurityRestController {
    private final IUserService securityService;

    @Override
    public ResponseEntity<?> login(LoginRequestDto user) {
        TokenResponseDto tokenResponseDto= securityService.login(user);
        Map<Object,Object> response= RestResponseDto.response(null, HttpStatus.FORBIDDEN);
        if (tokenResponseDto!=null){
            response = RestResponseDto.response(tokenResponseDto,HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}