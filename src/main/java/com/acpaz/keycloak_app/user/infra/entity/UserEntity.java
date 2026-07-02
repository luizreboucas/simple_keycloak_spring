package com.acpaz.keycloak_app.user.infra.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NotBlank
    private String username;

    @NotBlank
    private String email;

    @NotBlank
    @Column(name = "keycloak_id")
    private String keycloakId;

    public UserEntity(UUID id, String username, String email, String keycloakId){
        this.email = email;
        this.username = username;
        this.keycloakId = keycloakId;
        this.id = id;
    }

    public UserEntity(UUID id, String username, String email){
        this.email = email;
        this.username = username;
        this.id = id;
    }

    protected UserEntity() {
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
