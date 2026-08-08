package com.pratk.SaS.repository;

import com.pratk.SaS.entity.Client;
import com.pratk.SaS.mapper.ClientMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DatabaseRegisteredClientRepository
        implements RegisteredClientRepository {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public void save(RegisteredClient registeredClient) {

        Client client = clientMapper.toEntity(registeredClient);

        clientRepository.save(client);
    }

    @Override
    public RegisteredClient findById(String id) {

        Client client = clientRepository.findById(id)
                .orElse(null);

        if (client == null) {
            return null;
        }

        return clientMapper.toRegisteredClient(client);
    }

    @Override
    public RegisteredClient findByClientId(String clientId) {

        Client client = clientRepository.findByClientId(clientId)
                .orElse(null);

        if (client == null) {
            return null;
        }

        return clientMapper.toRegisteredClient(client);
    }
}