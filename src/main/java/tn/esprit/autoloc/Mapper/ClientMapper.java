package tn.esprit.autoloc.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // DTO d'entree -> Entite : les champs absents du DTO sont ignores ou calcules
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "dateInscription", expression = "java(java.time.LocalDate.now())")
    Client toEntity(ClientRequestDto dto);

    // Entite -> DTO de sortie (l'email, le numPermis, etc. ne sont pas exposes)
    ClientResponseDto toDto(Client client);

    List<ClientResponseDto> toDtoList(List<Client> clients);
}
