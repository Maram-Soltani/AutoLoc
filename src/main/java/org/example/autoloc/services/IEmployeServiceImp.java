package org.example.autoloc.services;

import lombok.AllArgsConstructor;
import org.example.autoloc.entities.Employe;
import org.example.autoloc.entities.Agence;
import org.example.autoloc.repositories.EmployeRepository;
import org.example.autoloc.repositories.AgenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class IEmployeServiceImp implements IEmployeService {

    @Autowired
    private EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    @Override
    public Employe ajouterEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe modifierEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> consulterEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Employe consulterEmployeById(long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerEmployeById(long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe e = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employe introuvable"));
        e.setAgence(null);
        return employeRepository.save(e);
    }

    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe e = employeRepository.findById(idEmploye)
                .orElseThrow(() ->
                        new RuntimeException("Employe introuvable"));
        Agence a = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable"));
        e.setAgence(a);
        return employeRepository.save(e);
    }
}
