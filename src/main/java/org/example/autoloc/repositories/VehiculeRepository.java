package org.example.autoloc.repositories;

import org.example.autoloc.entities.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.example.autoloc.entities.Vehicule;
import org.example.autoloc.entities.enums.StatutVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : marque contenant une chaîne saisie
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // Scénario 8 : tarif journalier supérieur à une valeur (100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : marque donnée ET statut donné (DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : véhicules d'un statut donné, triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 2
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 6
    List<Vehicule> findByModeloStartingWith(String debut);

    // Scénario 9
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // =====  JPQL =====

    // Véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> retrieveVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Nombre de véhicules par agence (JPQL, GROUP BY)
    @Query("SELECT a.nom, COUNT(v) FROM Vehicule v JOIN v.agence a GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}