package org.example.autoloc.services;

import lombok.AllArgsConstructor;
import org.example.autoloc.entities.Agence;
import org.example.autoloc.repositories.AgenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.autoloc.entities.Agence;
import org.example.autoloc.entities.Vehicule;
import org.example.autoloc.repositories.AgenceRepository;
import org.example.autoloc.repositories.VehiculeRepository;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.scheduling.annotation.Scheduled;


@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

   /* @Autowired*/
    private AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> consulterAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence consulterAgenceById(long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public void supprimerAgenceById(long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        Agence a = agenceRepository.save(agence);

        for (Vehicule v : agence.getVehicules()) {
            v.setAgence(a);
            vehiculeRepository.save(v);
        }

        return a;
    }

    @Override
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {

        // Récupérer la liste des agences
        List<Agence> agences = agenceRepository.findAll();

        // Afficher le nombre total
        System.out.println("Nombre total d'agences : "
                + agences.size());

        // Afficher la date et l'heure
        System.out.println("Date et heure : "
                + LocalDateTime.now());
    }
}
