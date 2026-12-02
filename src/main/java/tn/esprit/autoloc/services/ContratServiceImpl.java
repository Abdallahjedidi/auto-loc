package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Repositories.ContratRepo;

import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Repositories.ReservationRepo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContrat{

    private final ContratRepo ContratRepo;
    private final ReservationRepo ReservationRepo;
    @Override
    public Contrat ajouterContrat(Contrat co) {
        return ContratRepo.save(co);
    }

    @Override
    public void supprimerContrat(Long idContrat) {
        ContratRepo.deleteById(idContrat);

    }

    @Override
    public List<Contrat> recuppererContrat() {
        return ContratRepo.findAll();
    }

    @Override
    public Set<Contrat> findContrats() {
        return new HashSet<>(ContratRepo.findAll());
    }

    @Override
    public Contrat recupererContratById(Long idContrat) {
        return ContratRepo.findById(idContrat).get();
    }

    @Override
    public Contrat desaffecterContrat(Long idContrat) {
        Contrat obj = ContratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable avec id " + idContrat));
        obj.setReservation(null);
        return ContratRepo.save(obj);
    }

    @Override
    public Contrat affecterContrat(Long idContrat, Long idReservation) {
        Contrat obj = ContratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable avec id " + idContrat));
        Reservation parent = ReservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec id " + idReservation));
        obj.setReservation(parent);
        return ContratRepo.save(obj);
    }
}
