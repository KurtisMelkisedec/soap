package com.baobab.sdlc.web.controllers;

import com.baobab.sdlc.web.dtos.TokenResponseDto;
import com.baobab.sdlc.web.dtos.UserCreationDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/")

public interface IUserRestController {

    @PostMapping("guest/users")
    ResponseEntity<?> save(@RequestBody  UserCreationDto user);
    @GetMapping("guest/users")
    ResponseEntity<?>findAll();

    @PostMapping("guest/logout")
    ResponseEntity<?>logout(@RequestBody TokenResponseDto token);


}
