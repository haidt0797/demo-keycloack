package com.demo.demokeycloak.service;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;

public class KeycloakProvider {

    public static Keycloak getInstance() {
        return KeycloakBuilder.builder()
                .serverUrl("http://localhost:8888")
                .realm("master")
                .grantType(OAuth2Constants.PASSWORD)
                .clientId("admin-cli")
                .username("admin")
                .password("admin123")
                .build();
    }
}
