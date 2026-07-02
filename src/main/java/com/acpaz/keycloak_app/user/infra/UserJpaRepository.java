package com.acpaz.keycloak_app.user.infra;

import com.acpaz.keycloak_app.user.infra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
}
