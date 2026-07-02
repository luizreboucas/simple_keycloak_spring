package com.acpaz.keycloak_app.user.infra.adapter;
import com.acpaz.keycloak_app.user.domain.User;
import com.acpaz.keycloak_app.user.usecase.ports.IdentiyProvider;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.List;
import java.util.Map;

import static org.yaml.snakeyaml.nodes.Tag.STR;

@Service
public class IdentityProviderAdapter implements IdentiyProvider {
    @Value("${keycloak.admin.server-url}")
    String baseUrl;
    @Value("${keycloak.admin.client-id}")
    String clientId;
    @Value("${keycloak.admin.client-secret}")
    String clientSecret;
    private final RestClient restClient;
    private final String url = "http://localhost:8080/admin/realms/paz/users";
    public IdentityProviderAdapter(RestClient.Builder restClientBuilder){

        this.restClient = restClientBuilder.build();
    }

    public String getAdminToken(){
        LinkedMultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("client_id",clientId);
        body.add("client_secret", clientSecret);
        body.add("grant_type", "client_credentials");
        TokenResponse result = restClient
                .post()
                .uri(URI.create(baseUrl + "/realms/paz/protocol/openid-connect/token"))
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(body)
                .retrieve()
                .body(TokenResponse.class);
        if (result.accessToken.isBlank()){
            return "";
        }
        return result.accessToken();
    };

    @Override
    public String createUserIdentityProvider(User user, String password) {
        Map<String, Object> body = getStringObjectMap(user);
        var accessToken = getAdminToken();
        var result = restClient
                .post()
                .uri(URI.create(baseUrl) + "/admin/realms/paz/users")
                .header("Authorization", "Bearer " + accessToken)
                .body(body)
                .retrieve()
                .toBodilessEntity()
                .getHeaders()
                .getLocation();
        assert result != null;
        String path = result.getPath();
        return path.substring(path.lastIndexOf("/") + 1);
    }

    private static @NonNull Map<String, Object> getStringObjectMap(User user) {
        Map<String, Object> credential = Map.of(
                "type", "password",
                "value", "123456",
                "temporary", false
        );
        Map<String, Object> body = Map.of(
                "username", user.getUsername(),
                "email", user.getEmail(),
                "firstName", user.getUsername(),
                "lastName", user.getUsername(),
                "enabled", true,
                "emailVerified", false,
                "credentials", List.of(credential)
        );
        return body;
    }

    @Override
    public void deleteUserIdentityProvider(User user) {

    }
    private record TokenResponse(
            @JsonProperty("access_token")
            String accessToken
    ){

    }
}
