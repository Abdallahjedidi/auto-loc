package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.*;
import tn.esprit.autoloc.services.*;


import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservation iReservation;

    @PostMapping("/controller/AddReservation")
    public Reservation ajouterReservation(@RequestBody Reservation Reservation){
        return iReservation.ajouterReservation(Reservation);
    }
    @GetMapping("/controller/getAllReservations")
    public List<Reservation> getAllReservationsReservations(){
        return iReservation.recuppererReservation();
    }
    @GetMapping("/controller/GetReservation/{idReservation}")
    public Reservation getReservation(@PathVariable("idReservation") Long id){
        return iReservation.recupererReservationById(id);
    }
    @DeleteMapping("/controller/DeleteReservation/{idReservation}")
    public void supprimerReservation(@PathVariable("idReservation") Long idReservation){
        iReservation.supprimerReservation(idReservation);
    }

    @PutMapping("/controller/desaffecterReservationVehicule/{idReservation}")
    public Reservation desaffecterReservationVehicule(@PathVariable("idReservation") Long idReservation){
        return iReservation.desaffecterReservationVehicule(idReservation);
    }
    @PutMapping("/controller/affecterReservationVehicule/{idReservation}/{idVehicule}")
    public Reservation affecterReservationVehicule(@PathVariable("idReservation") Long idReservation, @PathVariable("idVehicule") Long idVehicule){
        return iReservation.affecterReservationVehicule(idReservation, idVehicule);
    }

    @PutMapping("/controller/desaffecterReservationClient/{idReservation}")
    public Reservation desaffecterReservationClient(@PathVariable("idReservation") Long idReservation){
        return iReservation.desaffecterReservationClient(idReservation);
    }
    @PutMapping("/controller/affecterReservationClient/{idReservation}/{idClient}")
    public Reservation affecterReservationClient(@PathVariable("idReservation") Long idReservation, @PathVariable("idClient") Long idClient){
        return iReservation.affecterReservationClient(idReservation, idClient);
    }

    // ---- Consultation via DTO (Activite DTO - Scenario 2) ----
    @GetMapping("/reservations")
    public List<ReservationResponseDto> getAllReservationsDto(){
        return iReservation.recupererReservationsDto();
    }
    @GetMapping("/reservations/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(@PathVariable("idClient") Long idClient){
        return iReservation.recupererReservationsByClient(idClient);
    }

    // ---- Atelier Keywords : Partie V - Scenario 14 ----
    @GetMapping("/reservations/debut-apres/{date}")
    public List<ReservationResponseDto> rechercherDebutApres(
            @PathVariable("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return iReservation.rechercherDebutApres(date);
    }
}
