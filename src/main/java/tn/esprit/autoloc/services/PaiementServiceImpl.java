package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.Repositories.PaiementRepo;

import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Repositories.ContratRepo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiement{
    private final PaiementRepo PaiementRepo;
    private final ContratRepo ContratRepo;
    @Override
    public Paiement ajouterPaiement(Paiement pa) {
        return PaiementRepo.save(pa);
    }

    @Override
    public void supprimerPaiement(Long idPaiement) {
        PaiementRepo.deleteById(idPaiement);

    }

    @Override
    public List<Paiement> recuppererPaiement() {
        return PaiementRepo.findAll();
    }

    @Override
    public Set<Paiement> findPaiements() {
        return new HashSet<>(PaiementRepo.findAll());
    }

    @Override
    public Paiement recupererPaiementById(Long idPaiement) {
        return PaiementRepo.findById(idPaiement).get();
    }

    @Override
    public Paiement desaffecterPaiement(Long idPaiement) {
        Paiement obj = PaiementRepo.findById(idPaiement)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable avec id " + idPaiement));
        obj.setContract(null);
        return PaiementRepo.save(obj);
    }

    @Override
    public Paiement affecterPaiement(Long idPaiement, Long idContrat) {
        Paiement obj = PaiementRepo.findById(idPaiement)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable avec id " + idPaiement));
        Contrat parent = ContratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable avec id " + idContrat));
        obj.setContract(parent);
        return PaiementRepo.save(obj);
    }
}
