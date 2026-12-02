package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Maintenance;
import tn.esprit.autoloc.Repositories.MaintenanceRepo;

import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.VehiculeRepo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenance{
    private final MaintenanceRepo MaintenanceRepo;
    private final VehiculeRepo VehiculeRepo;
    @Override
    public Maintenance ajouterMaintenance(Maintenance ma) {
        return MaintenanceRepo.save(ma);
    }

    @Override
    public void supprimerMaintenance(Long idMaintenance) {
        MaintenanceRepo.deleteById(idMaintenance);

    }

    @Override
    public List<Maintenance> recuppererMaintenance() {
        return MaintenanceRepo.findAll();
    }

    @Override
    public Set<Maintenance> findMaintenances() {
        return new HashSet<>(MaintenanceRepo.findAll());
    }

    @Override
    public Maintenance recupererMaintenanceById(Long idMaintenance) {
        return MaintenanceRepo.findById(idMaintenance).get();
    }

    @Override
    public Maintenance desaffecterMaintenance(Long idMaintenance) {
        Maintenance obj = MaintenanceRepo.findById(idMaintenance)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable avec id " + idMaintenance));
        obj.setVehicule(null);
        return MaintenanceRepo.save(obj);
    }

    @Override
    public Maintenance affecterMaintenance(Long idMaintenance, Long idVehicule) {
        Maintenance obj = MaintenanceRepo.findById(idMaintenance)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable avec id " + idMaintenance));
        Vehicule parent = VehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec id " + idVehicule));
        obj.setVehicule(parent);
        return MaintenanceRepo.save(obj);
    }
}
