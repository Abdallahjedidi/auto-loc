package tn.esprit.autoloc.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepo extends JpaRepository<Vehicule,Long>{

    // Partie I - Scenario 1 : vehicules d'une marque precise
    List<Vehicule> findByMarque(String marque);

    // Partie II - Scenario 5 : marque contenant une chaine
    List<Vehicule> findByMarqueContaining(String texte);

    // Partie III - Scenario 8 : tarif superieur a une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Partie IV - Scenario 11 : marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Partie VI - Scenario 17 : par statut, tries par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}
