package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Repositories.EquipementRepo;

import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.VehiculeRepo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipement{
    private final EquipementRepo EquipementRepo;
    private final VehiculeRepo VehiculeRepo;
    @Override
    public Equipement ajouterEquipement(Equipement eq) {
        return EquipementRepo.save(eq);
    }

    @Override
    public void supprimerEquipement(Long idEquipement) {
        EquipementRepo.deleteById(idEquipement);

    }

    @Override
    public List<Equipement> recuppererEquipement() {
        return EquipementRepo.findAll();
    }

    @Override
    public Set<Equipement> findEquipements() {
        return new HashSet<>(EquipementRepo.findAll());
    }

    @Override
    public Equipement recupererEquipementById(Long idEquipement) {
        return EquipementRepo.findById(idEquipement).get();
    }

    @Override
    public Equipement affecterEquipementAVehicule(Long idEquipement, Long idVehicule) {
        Equipement equipement = EquipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable avec id " + idEquipement));
        Vehicule vehicule = VehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec id " + idVehicule));
        if (equipement.getVehicule() == null) {
            equipement.setVehicule(new HashSet<>());
        }
        equipement.getVehicule().add(vehicule);
        return EquipementRepo.save(equipement);
    }

    @Override
    public Equipement desaffecterEquipementDeVehicule(Long idEquipement, Long idVehicule) {
        Equipement equipement = EquipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable avec id " + idEquipement));
        if (equipement.getVehicule() != null) {
            equipement.getVehicule().removeIf(v -> v.getIdVehicule().equals(idVehicule));
        }
        return EquipementRepo.save(equipement);
    }

    @Override
    public Equipement desaffecterEquipement(Long idEquipement) {
        Equipement equipement = EquipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable avec id " + idEquipement));
        if (equipement.getVehicule() != null) {
            equipement.getVehicule().clear();
        }
        return EquipementRepo.save(equipement);
    }
}
