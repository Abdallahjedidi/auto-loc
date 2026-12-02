package tn.esprit.autoloc.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.Entities.StatuResrvation;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate datDebut;
    private LocalDate datFin;
    private StatuResrvation statut;
    // infos du client
    private String nomClient;
    private String prenomClient;
    // infos du vehicule
    private String marque;
    private String modele;
    private String immatriculation;
}
