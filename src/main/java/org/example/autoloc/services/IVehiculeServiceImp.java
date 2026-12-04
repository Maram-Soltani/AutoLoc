package org.example.autoloc.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.example.autoloc.entities.Equipement;
import org.example.autoloc.entities.Vehicule;
import org.example.autoloc.entities.enums.CategorieVehicule;
import org.example.autoloc.repositories.EquipementRepository;
import org.example.autoloc.repositories.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import org.example.autoloc.entities.enums.StatutVehicule;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.scheduling.annotation.Scheduled;

@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule consulterVehiculeById(long idVehicule) {
        return vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable avec l'id : " + idVehicule));
    }

    @Override
    public void supprimerVehiculeById(long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        if (!v.getEquipements().contains(e)) {
            v.getEquipements().add(e);
        }
        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        v.getEquipements().remove(e);
        return vehiculeRepository.save(v);
    }

    // ===== Scénarios Keyword Spring Data JPA =====

    // Scénario 1
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // Scénario 5
    @Override
    public List<Vehicule> rechercherMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(chaine);
    }

    // Scénario 8
    @Override
    public List<Vehicule> rechercherTarifSuperieurA100() {
        return vehiculeRepository.findByTarifJournalierGreaterThan(new BigDecimal("100"));
    }

    // Scénario 11
    @Override
    public List<Vehicule> rechercherParMarqueDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // Scénario 17
    @Override
    public List<Vehicule> disponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    // ===== Tâches planifiées =====

    @Override
    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("Nombre total de véhicules : " + vehicules.size());
        System.out.println("Date et heure : " + LocalDateTime.now());
    }

    @Override
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();
        System.out.println("===== RAPPORT DES VEHICULES =====");
        System.out.println("Nombre total : " + total);
        System.out.println("Date et heure : " + LocalDateTime.now());
        System.out.println("=================================");
    }

    // Scénario 2
    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // Scénario 3
    @Override
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // Scénario 6
    @Override
    public List<Vehicule> rechercherModeleCommencePar(String debut) {
        return vehiculeRepository.findByModeloStartingWith(debut);
    }

    // Scénario 9
    @Override
    public List<Vehicule> rechercherTarifInferieurA50() {
        return vehiculeRepository.findByTarifJournalierLessThan(new BigDecimal("50"));
    }

    // Scénario 10
    @Override
    public List<Vehicule> rechercherTarifSuperieurOuEgalA80() {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(new BigDecimal("80"));
    }
    // JSQL
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.retrieveVehiculesByAgence(idAgence);
    }

    //3
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}