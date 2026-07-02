package com.acpaz.keycloak_app.user.usecase.ports;

import com.acpaz.keycloak_app.user.domain.User;

public interface IdentiyProvider {
    public String createUserIdentityProvider(User user, String password);
    public void deleteUserIdentityProvider(User user);
}
