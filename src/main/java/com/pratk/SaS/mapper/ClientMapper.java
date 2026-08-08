package com.pratk.SaS.mapper;

import com.pratk.SaS.entity.Client;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

@Component
public class ClientMapper {

    public RegisteredClient toRegisteredClient(Client client) {

        RegisteredClient.Builder builder =
                RegisteredClient.withId(client.getId())
                        .clientId(client.getClientId())
                        .clientSecret(client.getClientSecret())
                        .redirectUri(client.getRedirectUri())
                        .clientAuthenticationMethod(
                                ClientAuthenticationMethod.CLIENT_SECRET_BASIC
                        );

        // Grant Types
        Arrays.stream(client.getGrantTypes().split(","))
                .map(String::trim)
                .forEach(grant -> {

                    if (grant.equals("authorization_code")) {
                        builder.authorizationGrantType(
                                AuthorizationGrantType.AUTHORIZATION_CODE);
                    }

                    if (grant.equals("refresh_token")) {
                        builder.authorizationGrantType(
                                AuthorizationGrantType.REFRESH_TOKEN);
                    }
                });

        // Scopes
        Arrays.stream(client.getScopes().split(","))
                .map(String::trim)
                .forEach(builder::scope);

        builder.clientSettings(
                ClientSettings.builder()
                        .requireProofKey(false)
                        .build());

        TokenSettings tokenSettings = TokenSettings.builder()
                .accessTokenTimeToLive(Duration.ofMinutes(15))
                .refreshTokenTimeToLive(Duration.ofDays(30))
                .reuseRefreshTokens(false)                 // issue a new refresh token each time one is used
                .accessTokenFormat(OAuth2TokenFormat.SELF_CONTAINED) // JWT (default) vs REFERENCE (opaque)
                .build();

        builder.tokenSettings(tokenSettings);

        return builder.build();
    }

    public Client toEntity(RegisteredClient registeredClient) {

        Client client = new Client();

        client.setId(registeredClient.getId());

        client.setClientId(registeredClient.getClientId());

        client.setClientSecret(registeredClient.getClientSecret());

        client.setCreatedAt(Instant.now());

        client.setRedirectUri(
                registeredClient.getRedirectUris()
                        .stream()
                        .findFirst()
                        .orElse(null)
        );

        client.setGrantTypes(
                registeredClient.getAuthorizationGrantTypes()
                        .stream()
                        .map(AuthorizationGrantType::getValue)
                        .reduce((a, b) -> a + "," + b)
                        .orElse("")
        );

        client.setScopes(
                String.join(",", registeredClient.getScopes())
        );


        return client;
    }

}