
package org.example.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.example.autoloc.entities.Vehicule;
import org.example.autoloc.entities.enums.CategorieVehicule;
import org.example.autoloc.services.IVehiculeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private IVehiculeService vehiculeService;

    @PostMapping("/ajoute")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @GetMapping("/getAll")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @PutMapping("/update")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehiculeById(idVehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule,
                                       @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping(
            "/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule,
                                          @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Scénario 1
    @GetMapping("/getByMarque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 5
    @GetMapping("/marqueContient")
    public List<Vehicule> marqueContient(@RequestParam String chaine) {
        return vehiculeService.rechercherMarqueContenant(chaine);
    }

    // Scénario 8
    @GetMapping("/tarifSuperieur100")
    public List<Vehicule> tarifSuperieur100() {
        return vehiculeService.rechercherTarifSuperieurA100();
    }

    // Scénario 11
    @GetMapping("/marqueDisponible/{marque}")
    public List<Vehicule> marqueDisponible(@PathVariable String marque) {
        return vehiculeService.rechercherParMarqueDisponible(marque);
    }

    // Scénario 17
    @GetMapping("/disponiblesTriesParTarif")
    public List<Vehicule> disponiblesTriesParTarif() {
        return vehiculeService.disponiblesTriesParTarifCroissant();
    }

    // Scénario 2
    @GetMapping("/getByCategorie/{categorie}")
    public List<Vehicule> getByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    // Scénario 3
    @GetMapping("/disponibles")
    public List<Vehicule> disponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    // Scénario 6
    @GetMapping("/modeleCommencePar")
    public List<Vehicule> modeleCommencePar(@RequestParam String debut) {
        return vehiculeService.rechercherModeleCommencePar(debut);
    }

    // Scénario 9
    @GetMapping("/tarifInferieur50")
    public List<Vehicule> tarifInferieur50() {
        return vehiculeService.rechercherTarifInferieurA50();
    }

    // Scénario 10
    @GetMapping("/tarifSuperieurEgal80")
    public List<Vehicule> tarifSuperieurEgal80() {
        return vehiculeService.rechercherTarifSuperieurOuEgalA80();
    }
    //JSQL
    @GetMapping("/getByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    //3
    @GetMapping("/countByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
