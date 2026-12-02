package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Mapper.ClientMapper;
import tn.esprit.autoloc.Repositories.ClientRepo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient{

    private final ClientRepo clientRepo;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        return clientMapper.toDto(clientRepo.save(client));
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepo.deleteById(idClient);
    }

    @Override
    public List<ClientResponseDto> recuppererClient() {
        return clientMapper.toDtoList(clientRepo.findAll());
    }

    @Override
    public Set<Client> findClients() {
        return new HashSet<>(clientRepo.findAll());
    }

    @Override
    public ClientResponseDto recupererClientById(Long idClient) {
        Client client = clientRepo.findById(idClient)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Client introuvable avec id " + idClient));
        return clientMapper.toDto(client);
    }
}
