package com.baobab.sdlc.web.controllers.impl;

import com.baobab.sdlc.data.entities.AppUser;
import com.baobab.sdlc.security.services.ISecurityService;
import com.baobab.sdlc.web.controllers.IUserRestController;
import com.baobab.sdlc.web.dtos.RestResponseDto;
import com.baobab.sdlc.web.dtos.UserCreationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UserRestControllerImpl implements IUserRestController {
    private final ISecurityService securityService;
    @Override
    public ResponseEntity<?> save(UserCreationDto user) {
        System.out.println("WE HERE");
        AppUser appUser = securityService.saveUser(user);
        Map<Object,Object> response = RestResponseDto.response(null, HttpStatus.CONFLICT);
        if (appUser != null) {
            response = RestResponseDto.response(null, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> findAll() {
        return new ResponseEntity<>("kurtis", HttpStatus.OK);
    }
}
