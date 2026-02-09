package com.demo.demokeycloak.controller;

import com.demo.demokeycloak.dto.LoginRequest;
import com.demo.demokeycloak.service.KeycloakAuthService;
import com.demo.demokeycloak.util.ResponseData;
import com.demo.demokeycloak.util.ResponseUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final KeycloakAuthService authService;

    public AuthController(KeycloakAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseData<Object>> login(@RequestBody LoginRequest request) {
       return ResponseUtils.success(authService.login(request.getUsername(), request.getPassword()), HttpStatus.OK.value());
    }
}
