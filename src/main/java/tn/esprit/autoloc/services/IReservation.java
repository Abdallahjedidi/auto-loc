package tn.esprit.autoloc.services;

import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IReservation {
    Reservation ajouterReservation (Reservation  re);
    void supprimerReservation (Long idReservation );
    List<Reservation > recuppererReservation ();
    Set<Reservation > findReservations();
    Reservation  recupererReservationById(Long idReservation );
    Reservation desaffecterReservationVehicule(Long idReservation);
    Reservation affecterReservationVehicule(Long idReservation, Long idVehicule);
    Reservation desaffecterReservationClient(Long idReservation);
    Reservation affecterReservationClient(Long idReservation, Long idClient);
    List<ReservationResponseDto> recupererReservationsDto();
    List<ReservationResponseDto> recupererReservationsByClient(Long idClient);
    List<ReservationResponseDto> rechercherDebutApres(LocalDate date);
}
