package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservation iReservation;

    @PostMapping("/AddReservation")
    public Reservation ajouterReservation(@RequestBody Reservation Reservation){
        return iReservation.ajouterReservation(Reservation);
    }
    @GetMapping("/getAllReservations")
    public List<Reservation> getAllReservationsReservations(){
        return iReservation.recuppererReservation();
    }
    @GetMapping("/GetReservation/{idReservation}")
    public Reservation getReservation(@PathVariable("idReservation") Long id){
        return iReservation.recupererReservationById(id);
    }
    @DeleteMapping("/DeleteReservation/{idReservation}")
    public void supprimerReservation(@PathVariable("idReservation") Long idReservation){
        iReservation.supprimerReservation(idReservation);
    }
}
