package com.opshub.Controller;

import com.opshub.DTO.LoginRequest;
import com.opshub.DTO.LoginResponse;
import com.opshub.Service.AuthService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/login")
    public Authentication login(@RequestBody LoginRequest loginRequest){
        return authService.authenticate(loginRequest);
    }
}
