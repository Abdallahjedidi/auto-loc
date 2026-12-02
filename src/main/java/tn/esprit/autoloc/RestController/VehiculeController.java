package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import tn.esprit.autoloc.DTO.VehiculeResponseDto;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.math.BigDecimal;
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

    // ---- Atelier Keywords ----
    // Partie I - Scenario 1
    @GetMapping("/vehicules/marque/{marque}")
    public List<VehiculeResponseDto> rechercherParMarque(@PathVariable("marque") String marque){
        return iVehicule.rechercherParMarque(marque);
    }
    // Partie II - Scenario 5
    @GetMapping("/vehicules/marque-contient/{texte}")
    public List<VehiculeResponseDto> rechercherMarqueContenant(@PathVariable("texte") String texte){
        return iVehicule.rechercherMarqueContenant(texte);
    }
    // Partie III - Scenario 8
    @GetMapping("/vehicules/tarif-superieur/{tarif}")
    public List<VehiculeResponseDto> rechercherTarifSuperieur(@PathVariable("tarif") BigDecimal tarif){
        return iVehicule.rechercherTarifSuperieur(tarif);
    }
    // Partie IV - Scenario 11
    @GetMapping("/vehicules/marque/{marque}/statut/{statut}")
    public List<VehiculeResponseDto> rechercherParMarqueEtStatut(@PathVariable("marque") String marque,
                                                                 @PathVariable("statut") StatutVehicule statut){
        return iVehicule.rechercherParMarqueEtStatut(marque, statut);
    }
    // Partie VI - Scenario 17
    @GetMapping("/vehicules/disponibles/tri-tarif-croissant")
    public List<VehiculeResponseDto> rechercherDisponiblesTries(){
        return iVehicule.rechercherDisponiblesTriesParTarifCroissant();
    }
}
