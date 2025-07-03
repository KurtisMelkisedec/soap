package com.baobab.sdlc.web.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("api/guest")
public interface IReportRestController {

    @GetMapping("/reports")
    ResponseEntity<?>findAll();

    @GetMapping("/reports/user/{id}")
    ResponseEntity<?>findMyReport(@PathVariable Long id);


}
