package com.acpaz.keycloak_app.user.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientBuilder {
    @Bean
    RestClient.Builder builder(){
        return RestClient.builder();
    }
}
