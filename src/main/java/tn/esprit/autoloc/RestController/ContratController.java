package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class ContratController {
    private final IContrat iContrat;

    @PostMapping("/AddContrat")
    public Contrat ajouterContrat(@RequestBody Contrat Contrat){
        return iContrat.ajouterContrat(Contrat);
    }
    @GetMapping("/getAllContrats")
    public List<Contrat> getAllContratsContrats(){
        return iContrat.recuppererContrat();
    }
    @GetMapping("/GetContrat/{idContrat}")
    public Contrat getContrat(@PathVariable("idContrat") Long id){
        return iContrat.recupererContratById(id);
    }
    @DeleteMapping("/DeleteContrat/{idContrat}")
    public void supprimerContrat(@PathVariable("idContrat") Long idContrat){
        iContrat.supprimerContrat(idContrat);
    }

    @PutMapping("/desaffecterContrat/{idContrat}")
    public Contrat desaffecterContrat(@PathVariable("idContrat") Long idContrat){
        return iContrat.desaffecterContrat(idContrat);
    }
    @PutMapping("/affecterContrat/{idContrat}/{idReservation}")
    public Contrat affecterContrat(@PathVariable("idContrat") Long idContrat, @PathVariable("idReservation") Long idReservation){
        return iContrat.affecterContrat(idContrat, idReservation);
    }
}
