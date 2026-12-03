package com.cubefied.game.controllers;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/api/test")
@Validated 
@RequiredArgsConstructor 
public class TestController {
    @GetMapping
    public String hello() {
        return new String("Hello World!");
    }
    
}
