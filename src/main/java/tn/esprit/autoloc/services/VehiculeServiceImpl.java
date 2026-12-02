package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.VehiculeRepo;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Repositories.AgenceRepo;
import tn.esprit.autoloc.DTO.VehiculeResponseDto;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Mapper.VehiculeMapper;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule{
    private final VehiculeRepo VehiculeRepo;
    private final AgenceRepo AgenceRepo;
    private final VehiculeMapper vehiculeMapper;
    @Override
    public Vehicule ajouterVehicule(Vehicule pa) {
        return VehiculeRepo.save(pa);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        VehiculeRepo.deleteById(idVehicule);

    }

    @Override
    public List<Vehicule> recuppererVehicule() {
        return VehiculeRepo.findAll();
    }

    @Override
    public Set<Vehicule> findVehicules() {
        return new HashSet<>(VehiculeRepo.findAll());
    }

    @Override
    public Vehicule recupererVehiculeById(Long idVehicule) {
        return VehiculeRepo.findById(idVehicule).get();
    }

    @Override
    public Vehicule desaffecterVehicule(Long idVehicule) {
        Vehicule obj = VehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec id " + idVehicule));
        obj.setAgence(null);
        return VehiculeRepo.save(obj);
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule obj = VehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec id " + idVehicule));
        Agence parent = AgenceRepo.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable avec id " + idAgence));
        obj.setAgence(parent);
        return VehiculeRepo.save(obj);
    }

    @Override
    public List<VehiculeResponseDto> rechercherParMarque(String marque) {
        return vehiculeMapper.toDtoList(VehiculeRepo.findByMarque(marque));
    }

    @Override
    public List<VehiculeResponseDto> rechercherMarqueContenant(String texte) {
        return vehiculeMapper.toDtoList(VehiculeRepo.findByMarqueContaining(texte));
    }

    @Override
    public List<VehiculeResponseDto> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeMapper.toDtoList(VehiculeRepo.findByTarifJournalierGreaterThan(tarif));
    }

    @Override
    public List<VehiculeResponseDto> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeMapper.toDtoList(VehiculeRepo.findByMarqueAndStatut(marque, statut));
    }

    @Override
    public List<VehiculeResponseDto> rechercherDisponiblesTriesParTarifCroissant() {
        return vehiculeMapper.toDtoList(
                VehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }
}
