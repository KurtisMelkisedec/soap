package com.baobab.sdlc.web.controllers;

import com.baobab.sdlc.web.dtos.UserCreationDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/guest/users")

public interface IUserRestController {

    @PostMapping
    ResponseEntity<?> save(@RequestBody @Validated UserCreationDto user);
    @GetMapping
    ResponseEntity<?>findAll();
}
