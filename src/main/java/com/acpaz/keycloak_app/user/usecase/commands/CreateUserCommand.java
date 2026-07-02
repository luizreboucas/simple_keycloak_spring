package com.acpaz.keycloak_app.user.usecase.commands;

public record CreateUserCommand (String username, String email, String password){
}
