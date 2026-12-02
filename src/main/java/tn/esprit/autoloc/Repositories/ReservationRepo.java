package tn.esprit.autoloc.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Reservation;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepo extends JpaRepository<Reservation,Long>{
    List<Reservation> findByClientIdClient(Long idClient);

    // Partie V - Scenario 14 : date de debut posterieure a une date donnee
    List<Reservation> findByDatDebutAfter(LocalDate date);
}
