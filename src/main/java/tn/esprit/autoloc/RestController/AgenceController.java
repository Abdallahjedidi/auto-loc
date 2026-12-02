package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.Repositories.EmployeRepo;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class AgenceController {
    private final IAgence iAgence;
    private final EmployeRepo employeRepo;

    @PostMapping("/AddAgence")
    public Agence ajouterAgence(@RequestBody Agence agence){
        return iAgence.ajouterAgence(agence);
    }
    @GetMapping("/getAllAgences")
    public List<Agence> getAllAgencesAgences(){
        return iAgence.recuppererAgence();
    }
    @GetMapping("/GetAgence/{idAgence}")
    public Agence getAgence(@PathVariable("idAgence") Long id){
        return iAgence.recupererAgenceById(id);
    }
    @DeleteMapping("/DeleteAgence/{idAgence}")
    public void supprimerAgence(@PathVariable("idAgence") Long idAgence){
        iAgence.supprimerAgence(idAgence);
    }


}
