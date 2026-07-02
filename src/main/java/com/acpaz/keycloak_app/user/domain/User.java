package com.acpaz.keycloak_app.user.domain;

import java.util.UUID;

public class User {
    private UUID id;
    private String username;
    private String email;
    private String keycloakId;

    public User(String username, String email){
        this.username = username;
        this.email = email;
    }
    public User(UUID id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public User(UUID id, String username, String email, String keycloakId) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.keycloakId = keycloakId;
    }

    public static User create(String username, String email){
        if (username.isBlank() || email.isBlank()){
            throw new RuntimeException("Faltam dados");
        }
        return new User(username, email);
    }
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKeycloakId() {
        return keycloakId;
    }

    public void setKeycloakId(String keycloakId) {
        this.keycloakId = keycloakId;
    }
}
