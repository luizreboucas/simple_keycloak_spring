package com.acpaz.keycloak_app.user.api;

import java.util.UUID;

public record UserCreatedDto (String username, String email, String keycloakId, UUID id) {
}
