package com.example.demo.auth.controller;


import com.example.demo.auth.dto.AuthResponseDTO;
import com.example.demo.auth.dto.LoginRequestDTO;
import com.example.demo.auth.dto.RegisterRequestDTO;
import com.example.demo.auth.service.LoginService;
import com.example.demo.auth.service.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final RegisterService registerService;
    private final LoginService loginService;

    @PostMapping("/register")
    public AuthResponseDTO register(@RequestBody RegisterRequestDTO request) {
        return registerService.register(request);
    }
    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody LoginRequestDTO request) {
        return loginService.login(request);
    }

}
