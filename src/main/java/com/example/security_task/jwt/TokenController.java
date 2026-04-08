package com.example.security_task.jwt;

import org.springframework.beans.factory.annotation.Autowired;import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {


    private final JwtTokenService jwtTokenService;

    @Autowired
    public TokenController(JwtTokenService jwtTokenService) {
        this.jwtTokenService = jwtTokenService;
    }

    @GetMapping("/generate-token")
    public ResponseEntity<String> generateToken(@RequestParam String username) {
        String token = jwtTokenService.generateToken(username.trim());
         return ResponseEntity.ok(token);
    }
}

