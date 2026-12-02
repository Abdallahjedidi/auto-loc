package tn.esprit.autoloc.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.VehiculeResponseDto;
import tn.esprit.autoloc.Entities.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    VehiculeResponseDto toDto(Vehicule vehicule);
    List<VehiculeResponseDto> toDtoList(List<Vehicule> vehicules);
}
