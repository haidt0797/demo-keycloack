package com.demo.demokeycloak.controller;

import com.demo.demokeycloak.dto.CreateUserRequest;
import com.demo.demokeycloak.service.KeycloakAuthService;
import com.demo.demokeycloak.service.KeycloakUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final KeycloakUserService userService;

    public AdminController(KeycloakUserService keycloakUserService) {
        this.userService = keycloakUserService;
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest req) {
        userService.createUser(req);
        return ResponseEntity.ok("User created");
    }

}
