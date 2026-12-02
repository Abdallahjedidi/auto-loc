package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehicule iVehicule;

    @PostMapping("/AddVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule Vehicule){
        return iVehicule.ajouterVehicule(Vehicule);
    }
    @GetMapping("/getAllVehicules")
    public List<Vehicule> getAllVehiculesVehicules(){
        return iVehicule.recuppererVehicule();
    }
    @GetMapping("/GetVehicule/{idVehicule}")
    public Vehicule getVehicule(@PathVariable("idVehicule") Long id){
        return iVehicule.recupererVehiculeById(id);
    }
    @DeleteMapping("/DeleteVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable("idVehicule") Long idVehicule){
        iVehicule.supprimerVehicule(idVehicule);
    }

    @PutMapping("/desaffecterVehicule/{idVehicule}")
    public Vehicule desaffecterVehicule(@PathVariable("idVehicule") Long idVehicule){
        return iVehicule.desaffecterVehicule(idVehicule);
    }
    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable("idVehicule") Long idVehicule, @PathVariable("idAgence") Long idAgence){
        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }
}
