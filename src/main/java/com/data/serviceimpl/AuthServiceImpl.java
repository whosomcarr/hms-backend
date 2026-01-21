package com.data.serviceimpl;

import com.data.dto.auth.AuthResponseDto;
import com.data.dto.auth.LoginRequestDto;
import com.data.security.JwtUtile;

//import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.data.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtile jwtUtil;

    @Override
    public AuthResponseDto login(LoginRequestDto request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        String token = jwtUtil.generateToken(request.getEmail());

        String role = authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        return new AuthResponseDto(
                request.getEmail(),
                role,
                token
        );
    }
}