package com.acpaz.keycloak_app.user.api;

import com.acpaz.keycloak_app.user.domain.User;
import com.acpaz.keycloak_app.user.usecase.CreateUser;
import com.acpaz.keycloak_app.user.usecase.commands.CreateUserCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class UserController {
    private final CreateUser createUser;

    public UserController(CreateUser createUser){
        this.createUser = createUser;
    }

    @GetMapping("/public/me")
    public String getWithoutToken(){
        return "Essa rota está liberada";
    }

    @GetMapping("/me")
    public String getWithToken(@AuthenticationPrincipal Jwt jwt){
        var user = jwt.getSubject();
        return "Usuário logado: " + user;

    }

    @PostMapping("public/create")
    ResponseEntity<UserCreatedDto> createUser(@RequestBody CreateUserRequest userData){
        CreateUserCommand cmd = new CreateUserCommand(userData.username(), userData.email(), userData.password());
        User createdUser = createUser.execute(cmd);
        return ResponseEntity
                .ok(new UserCreatedDto(
                        createdUser.getUsername(),
                        createdUser.getEmail(),
                        createdUser.getKeycloakId(),
                        createdUser.getId() ));

    }
}
