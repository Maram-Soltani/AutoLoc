package org.example.autoloc.services;

import org.example.autoloc.entities.Vehicule;
import java.util.List;
import org.example.autoloc.entities.enums.CategorieVehicule;
import java.math.BigDecimal;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(long idVehicule);
    void supprimerVehiculeById(long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    void actualiserEtatVehicules();
    void genererRapportVehicules();
    // Scénarios Keyword
    List<Vehicule> rechercherParMarque(String marque);                 // 1
    List<Vehicule> rechercherMarqueContenant(String chaine);           // 5
    List<Vehicule> rechercherTarifSuperieurA100();                     // 8
    List<Vehicule> rechercherParMarqueDisponible(String marque);       // 11
    List<Vehicule> disponiblesTriesParTarifCroissant();// 17

    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);   // 2
    List<Vehicule> rechercherDisponibles();                               // 3
    List<Vehicule> rechercherModeleCommencePar(String debut);             // 6
    List<Vehicule> rechercherTarifInferieurA50();                         // 9
    List<Vehicule> rechercherTarifSuperieurOuEgalA80();// 10

    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}
