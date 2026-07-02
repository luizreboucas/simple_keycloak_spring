package com.acpaz.keycloak_app.user.api;

public record CreateUserRequest (String username, String email, String password) {
}
