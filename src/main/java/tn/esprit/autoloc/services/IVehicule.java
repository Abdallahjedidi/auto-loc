package tn.esprit.autoloc.services;

import tn.esprit.autoloc.DTO.VehiculeResponseDto;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehicule {
    Vehicule ajouterVehicule (Vehicule  ve);
    void supprimerVehicule (Long idVehicule );
    List<Vehicule > recuppererVehicule ();
    Set<Vehicule > findVehicules();
    Vehicule  recupererVehiculeById(Long idVehicule );
    Vehicule desaffecterVehicule(Long idVehicule);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    List<VehiculeResponseDto> rechercherParMarque(String marque);
    List<VehiculeResponseDto> rechercherMarqueContenant(String texte);
    List<VehiculeResponseDto> rechercherTarifSuperieur(BigDecimal tarif);
    List<VehiculeResponseDto> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
    List<VehiculeResponseDto> rechercherDisponiblesTriesParTarifCroissant();
}
