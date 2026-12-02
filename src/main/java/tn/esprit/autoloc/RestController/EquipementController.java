package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class EquipementController {
    private final IEquipement iEquipement;

    @PostMapping("/AddEquipement")
    public Equipement ajouterEquipement(@RequestBody Equipement Equipement){
        return iEquipement.ajouterEquipement(Equipement);
    }
    @GetMapping("/getAllEquipements")
    public List<Equipement> getAllEquipementsEquipements(){
        return iEquipement.recuppererEquipement();
    }
    @GetMapping("/GetEquipement/{idEquipement}")
    public Equipement getEquipement(@PathVariable("idEquipement") Long id){
        return iEquipement.recupererEquipementById(id);
    }
    @DeleteMapping("/DeleteEquipement/{idEquipement}")
    public void supprimerEquipement(@PathVariable("idEquipement") Long idEquipement){
        iEquipement.supprimerEquipement(idEquipement);
    }

    @PutMapping("/affecterEquipementAVehicule/{idEquipement}/{idVehicule}")
    public Equipement affecterEquipementAVehicule(@PathVariable("idEquipement") Long idEquipement, @PathVariable("idVehicule") Long idVehicule){
        return iEquipement.affecterEquipementAVehicule(idEquipement, idVehicule);
    }
    @PutMapping("/desaffecterEquipementDeVehicule/{idEquipement}/{idVehicule}")
    public Equipement desaffecterEquipementDeVehicule(@PathVariable("idEquipement") Long idEquipement, @PathVariable("idVehicule") Long idVehicule){
        return iEquipement.desaffecterEquipementDeVehicule(idEquipement, idVehicule);
    }
    @PutMapping("/desaffecterEquipement/{idEquipement}")
    public Equipement desaffecterEquipement(@PathVariable("idEquipement") Long idEquipement){
        return iEquipement.desaffecterEquipement(idEquipement);
    }
}
