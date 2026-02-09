package com.demo.demokeycloak.service;

import com.demo.demokeycloak.dto.CreateUserRequest;
import jakarta.ws.rs.core.Response;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KeycloakUserService {

    public void createUser(CreateUserRequest request) {

        Keycloak keycloak = KeycloakProvider.getInstance();
        RealmResource realm = keycloak.realm("demo-realm");
        UsersResource users = realm.users();

        // 1️⃣ User info
        UserRepresentation user = new UserRepresentation();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setEnabled(true);
        user.setEmailVerified(false);

        // 2️⃣ Create user
        Response response = users.create(user);

        if (response.getStatus() != 201) {
            throw new RuntimeException("Create user failed: " + response.getStatus());
        }

        String userId = response.getLocation().getPath().replaceAll(".*/([^/]+)$", "$1");

        // 3️⃣ Set password
        CredentialRepresentation password = new CredentialRepresentation();
        password.setType(CredentialRepresentation.PASSWORD);
        password.setValue(request.getPassword());
        password.setTemporary(false);

        users.get(userId).resetPassword(password);

        // 4️⃣ Gán realm role
        List<RoleRepresentation> roles = request.getRoles().stream().map(
                role -> realm.roles().get(role).toRepresentation()
        ).collect(Collectors.toList());

        users.get(userId)
                .roles()
                .realmLevel()
                .add(roles);
    }
}
