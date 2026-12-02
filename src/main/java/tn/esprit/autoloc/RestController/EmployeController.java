package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class EmployeController {
    private final IEmploye iEmploye;

    @PostMapping("/AddEmploye")
    public Employe ajouterEmploye(@RequestBody Employe Employe){
        return iEmploye.ajouterEmploye(Employe);
    }
    @GetMapping("/getAllEmployes")
    public List<Employe> getAllEmployesEmployes(){
        return iEmploye.recuppererEmploye();
    }
    @GetMapping("/GetEmploye/{idEmploye}")
    public Employe getEmploye(@PathVariable("idEmploye") Long id){
        return iEmploye.recupererEmployeById(id);
    }
    @DeleteMapping("/DeleteEmploye/{idEmploye}")
    public void supprimerEmploye(@PathVariable("idEmploye") Long idEmploye){
        iEmploye.supprimerEmploye(idEmploye);
    }
    @PutMapping("/desafectemploye/{idEmploye}")
    public Employe desaffecter(@PathVariable("idEmploye") Long idEmploye){
        return iEmploye.desaffecterEmploye(idEmploye);
    }
    @PutMapping("/affecteEmploye/{idEmploye}/{idAgence}")
    public Employe affecter(@PathVariable("idEmploye") Long idEmploye,@PathVariable("idAgence") Long idAgence){
        return iEmploye.affecterEmploye(idEmploye,idAgence);
    }
}
