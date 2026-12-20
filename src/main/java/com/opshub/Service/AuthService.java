package com.opshub.Service;

import com.opshub.DTO.LoginRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    public AuthService(AuthenticationManager authenticationManager){
        this.authenticationManager = authenticationManager;
    }
    public Authentication authenticate(LoginRequest loginRequest){
        Authentication authenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword());
        return authenticationManager.authenticate(authenticationToken);
    }
}


/*package com.opshub.Service;

import com.opshub.DTO.LoginRequest;
import com.opshub.DTO.LoginResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }
    public LoginResponse authenticate(LoginRequest loginRequest) {
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                );
        Authentication authenticatedUser =
                authenticationManager.authenticate(authentication);
        String token = jwtService.generateToken(authenticatedUser);
        return new LoginResponse(
                token,
                "Bearer",
                3600L
        );
    }
}*/

