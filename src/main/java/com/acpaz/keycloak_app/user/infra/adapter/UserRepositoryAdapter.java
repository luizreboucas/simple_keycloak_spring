package com.acpaz.keycloak_app.user.infra.adapter;

import com.acpaz.keycloak_app.user.domain.User;
import com.acpaz.keycloak_app.user.infra.UserJpaRepository;
import com.acpaz.keycloak_app.user.infra.entity.UserEntity;
import com.acpaz.keycloak_app.user.infra.mapper.UserMapper;
import com.acpaz.keycloak_app.user.usecase.ports.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryAdapter implements UserRepository {
    private final UserJpaRepository repository;

    public UserRepositoryAdapter(UserJpaRepository repository){
        this.repository = repository;
    }
    @Override
    public User getById(UUID id) {
        Optional<UserEntity> user = repository.findById(id);

        return UserMapper.toDomain(user.get());
    }

    @Override
    public User create(User user) {
        UserEntity newUser = UserMapper.toEntity(user);
        UserEntity dbUser = repository.save(newUser);
        return UserMapper.toDomain(dbUser);
    }

    @Override
    public List<User> getAll() {
        return repository
                .findAll()
                .stream()
                .map(UserMapper::toDomain)
                .toList();
    }
}
