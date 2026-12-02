package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class PaiementController {
    private final IPaiement iPaiement;

    @PostMapping("/AddPaiement")
    public Paiement ajouterPaiement(@RequestBody Paiement Paiement){
        return iPaiement.ajouterPaiement(Paiement);
    }
    @GetMapping("/getAllPaiements")
    public List<Paiement> getAllPaiementsPaiements(){
        return iPaiement.recuppererPaiement();
    }
    @GetMapping("/GetPaiement/{idPaiement}")
    public Paiement getPaiement(@PathVariable("idPaiement") Long id){
        return iPaiement.recupererPaiementById(id);
    }
    @DeleteMapping("/DeletePaiement/{idPaiement}")
    public void supprimerPaiement(@PathVariable("idPaiement") Long idPaiement){
        iPaiement.supprimerPaiement(idPaiement);
    }

    @PutMapping("/desaffecterPaiement/{idPaiement}")
    public Paiement desaffecterPaiement(@PathVariable("idPaiement") Long idPaiement){
        return iPaiement.desaffecterPaiement(idPaiement);
    }
    @PutMapping("/affecterPaiement/{idPaiement}/{idContrat}")
    public Paiement affecterPaiement(@PathVariable("idPaiement") Long idPaiement, @PathVariable("idContrat") Long idContrat){
        return iPaiement.affecterPaiement(idPaiement, idContrat);
    }
}
