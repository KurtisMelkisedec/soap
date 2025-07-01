package com.baobab.sdlc.security.controllers;

import com.baobab.sdlc.web.dtos.LoginRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/")
public interface ISecurityRestController {

    @PostMapping("guest/login")
    ResponseEntity<?> login(@RequestBody LoginRequestDto user);
}