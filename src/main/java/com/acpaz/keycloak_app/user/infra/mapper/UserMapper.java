package com.acpaz.keycloak_app.user.infra.mapper;

import com.acpaz.keycloak_app.user.domain.User;
import com.acpaz.keycloak_app.user.infra.entity.UserEntity;

public class UserMapper {

    public static User toDomain(UserEntity dbUser){
        return new User(dbUser.getId(), dbUser.getUsername(), dbUser.getEmail(), dbUser.getKeycloakId());
    }

    public static UserEntity toEntity(User user){
        return new UserEntity(user.getId(), user.getUsername(), user.getEmail(), user.getKeycloakId());
    }
}
