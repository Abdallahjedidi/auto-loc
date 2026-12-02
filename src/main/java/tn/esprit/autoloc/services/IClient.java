package tn.esprit.autoloc.services;

import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;

import java.util.*;

public interface IClient {
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    void supprimerClient(Long idClient);
    List<ClientResponseDto> recuppererClient();
    Set<Client> findClients();
    ClientResponseDto recupererClientById(Long idClient);
}
