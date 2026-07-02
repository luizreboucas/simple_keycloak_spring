package com.acpaz.keycloak_app.user.usecase.ports;

import com.acpaz.keycloak_app.user.domain.User;

import java.util.List;
import java.util.UUID;

public interface UserRepository {

    User getById(UUID id);
    User create(User user);
    List<User> getAll();
}
