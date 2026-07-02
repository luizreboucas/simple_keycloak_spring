package com.acpaz.keycloak_app.user.usecase;

import com.acpaz.keycloak_app.user.domain.User;
import com.acpaz.keycloak_app.user.usecase.commands.CreateUserCommand;
import com.acpaz.keycloak_app.user.usecase.ports.IdentiyProvider;
import com.acpaz.keycloak_app.user.usecase.ports.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateUser {
    private final UserRepository userRepository;
    private final IdentiyProvider identiyProvider;

    public CreateUser(UserRepository userRepository, IdentiyProvider identiyProvider){
        this.userRepository = userRepository;
        this.identiyProvider = identiyProvider;
    }

    public User execute(CreateUserCommand cmd){
        User newUser = User.create(cmd.username(), cmd.email());
        try{
            String keycloakId = identiyProvider.createUserIdentityProvider(newUser, cmd.password());
            newUser.setKeycloakId(keycloakId);
        }
        catch (Exception exception) {
            identiyProvider.deleteUserIdentityProvider(newUser);
        }
        return userRepository.create(newUser);
    }
}
