



package com.data.controller;

//import java.net.http.HttpHeaders;

//import org.hibernate.mapping.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.http.ResponseCookie;
import com.data.dto.auth.AuthResponseDto;
import com.data.dto.auth.LoginRequestDto;
import com.data.dto.auth.RegisterRequestDto;
import com.data.service.AuthService;
import com.data.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.web.bind.annotation.*;

import java.util.Map;

//import jakarta.servlet.http.HttpServletResponse;

//import org.springframework.http.HttpHeaders;
//import org.springframework.http.ResponseCookie;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequestDto request
    ) {
        String message = userService.registerUser(request);
        return ResponseEntity.ok(message);
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {

        if (authentication == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "error", "Unauthorized",
                            "message", "User not authenticated"
                    ));
        }

        return ResponseEntity.ok(
            Map.of(
                "email", authentication.getName(),
                "role", authentication.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority()
            )
        );
    }
   

    
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequestDto request,
            HttpServletResponse response
    ) {
        AuthResponseDto authResponse = authService.login(request);

        ResponseCookie cookie = ResponseCookie.from("jwt", authResponse.getToken())
                .httpOnly(true)          // JS cannot access
                .secure(false)           // true in HTTPS
                .path("/")
                .maxAge(24 * 60 * 60)
                .sameSite("Lax")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        // ✅ RETURN ONLY SAFE DATA
        return ResponseEntity.ok(
                Map.of(
                        "email", authResponse.getEmail(),
                        "role", authResponse.getRole()
                )
        );
    }



@PostMapping("/logout")
public ResponseEntity<?> logout(HttpServletResponse response) {

    ResponseCookie cookie = ResponseCookie.from("jwt", "")
            .httpOnly(true)
            .secure(false) // true in production
            .path("/")
            .maxAge(0)     // 🔥 delete cookie
            .sameSite("Strict")
            .build();

    return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, cookie.toString())
            .body("Logged out successfully");
}}
