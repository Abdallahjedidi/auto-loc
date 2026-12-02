package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class MaintenanceController {
    private final IMaintenance iMaintenance;

    @PostMapping("/AddMaintenance")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance Maintenance){
        return iMaintenance.ajouterMaintenance(Maintenance);
    }
    @GetMapping("/getAllMaintenances")
    public List<Maintenance> getAllMaintenancesMaintenances(){
        return iMaintenance.recuppererMaintenance();
    }
    @GetMapping("/GetMaintenance/{idMaintenance}")
    public Maintenance getMaintenance(@PathVariable("idMaintenance") Long id){
        return iMaintenance.recupererMaintenanceById(id);
    }
    @DeleteMapping("/DeleteMaintenance/{idMaintenance}")
    public void supprimerMaintenance(@PathVariable("idMaintenance") Long idMaintenance){
        iMaintenance.supprimerMaintenance(idMaintenance);
    }

    @PutMapping("/desaffecterMaintenance/{idMaintenance}")
    public Maintenance desaffecterMaintenance(@PathVariable("idMaintenance") Long idMaintenance){
        return iMaintenance.desaffecterMaintenance(idMaintenance);
    }
    @PutMapping("/affecterMaintenance/{idMaintenance}/{idVehicule}")
    public Maintenance affecterMaintenance(@PathVariable("idMaintenance") Long idMaintenance, @PathVariable("idVehicule") Long idVehicule){
        return iMaintenance.affecterMaintenance(idMaintenance, idVehicule);
    }
}
