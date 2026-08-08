package com.pratk.SaS.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;

import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class ClientInitializer {

    private final RegisteredClientRepository registeredClientRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initializeClient() {

        return args -> {

            RegisteredClient existingClient =
                    registeredClientRepository.findByClientId("movie-client");

            if (existingClient == null) {

                RegisteredClient movieClient =
                        RegisteredClient.withId(UUID.randomUUID().toString())
                                .clientId("movie-client")
                                .clientSecret(passwordEncoder.encode("secret"))
                                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                                .redirectUri("https://oauth.pstmn.io/v1/callback")
                                .scope(OidcScopes.OPENID)
                                .scope("profile")
                                .scope("movie.read")
                                .clientSettings(ClientSettings.builder()
                                        .requireProofKey(false)
                                        .build())
                                .build();

                registeredClientRepository.save(movieClient);

                System.out.println("Movie Client Created Successfully");
            } else {
                System.out.println("Movie Client Already Exists");
            }
        };
    }
}