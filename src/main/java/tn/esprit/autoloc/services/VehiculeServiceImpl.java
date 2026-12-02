package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.VehiculeRepo;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Repositories.AgenceRepo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule{
    private final VehiculeRepo VehiculeRepo;
    private final AgenceRepo AgenceRepo;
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
}
