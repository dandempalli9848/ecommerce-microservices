package com.ecommerce.auth_service.controller;

import com.ecommerce.auth_service.RequestDTo.LoginRequest;
import com.ecommerce.auth_service.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

JwtService jwtService;
@Autowired
    public AuthController(JwtService jwtService){
    this.jwtService=jwtService;
}
@PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
    return jwtService.generateToken(loginRequest.getUsername());
}
}
