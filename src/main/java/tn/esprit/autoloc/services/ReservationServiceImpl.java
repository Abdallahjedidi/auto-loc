package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Mapper.ReservationMapper;
import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Repositories.ReservationRepo;

import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.VehiculeRepo;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Repositories.ClientRepo;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservation{
    private final ReservationRepo ReservationRepo;
    private final VehiculeRepo VehiculeRepo;
    private final ClientRepo ClientRepo;
    private final ReservationMapper reservationMapper;
    @Override
    public Reservation ajouterReservation(Reservation re) {
        return ReservationRepo.save(re);
    }

    @Override
    public void supprimerReservation(Long idReservation) {
        ReservationRepo.deleteById(idReservation);

    }

    @Override
    public List<Reservation> recuppererReservation() {
        return ReservationRepo.findAll();
    }

    @Override
    public Set<Reservation> findReservations() {
        return new HashSet<>(ReservationRepo.findAll());
    }

    @Override
    public Reservation recupererReservationById(Long idReservation) {
        return ReservationRepo.findById(idReservation).get();
    }

    @Override
    public Reservation desaffecterReservationVehicule(Long idReservation) {
        Reservation obj = ReservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec id " + idReservation));
        obj.setVehicule(null);
        return ReservationRepo.save(obj);
    }

    @Override
    public Reservation affecterReservationVehicule(Long idReservation, Long idVehicule) {
        Reservation obj = ReservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec id " + idReservation));
        Vehicule parent = VehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable avec id " + idVehicule));
        obj.setVehicule(parent);
        return ReservationRepo.save(obj);
    }

    @Override
    public Reservation desaffecterReservationClient(Long idReservation) {
        Reservation obj = ReservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec id " + idReservation));
        obj.setClient(null);
        return ReservationRepo.save(obj);
    }

    @Override
    public Reservation affecterReservationClient(Long idReservation, Long idClient) {
        Reservation obj = ReservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec id " + idReservation));
        Client parent = ClientRepo.findById(idClient)
                .orElseThrow(() -> new RuntimeException("Client introuvable avec id " + idClient));
        obj.setClient(parent);
        return ReservationRepo.save(obj);
    }

    @Override
    public List<ReservationResponseDto> recupererReservationsDto() {
        return reservationMapper.toDtoList(ReservationRepo.findAll());
    }

    @Override
    public List<ReservationResponseDto> recupererReservationsByClient(Long idClient) {
        return reservationMapper.toDtoList(ReservationRepo.findByClientIdClient(idClient));
    }

    @Override
    public List<ReservationResponseDto> rechercherDebutApres(LocalDate date) {
        return reservationMapper.toDtoList(ReservationRepo.findByDatDebutAfter(date));
    }
}
