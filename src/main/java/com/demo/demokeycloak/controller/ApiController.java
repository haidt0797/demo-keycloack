package com.demo.demokeycloak.controller;

import com.demo.demokeycloak.util.ResponseData;
import com.demo.demokeycloak.util.ResponseUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/me")
    public ResponseEntity<ResponseData<Map<String, Object>>> me(@AuthenticationPrincipal Jwt jwt) {
        return ResponseUtils.success(Map.of(
                "sub", jwt.getSubject(),
                "username", jwt.getClaim("preferred_username"),
                "email", jwt.getClaim("email"),
                "roles", jwt.getClaim("realm_access")), HttpStatus.OK.value());
    }

    @GetMapping("/role")
    public ResponseEntity<ResponseData<Object>> me(Authentication authentication) {
        return ResponseUtils.success(authentication.getAuthorities(), HttpStatus.OK.value());
    }
}
