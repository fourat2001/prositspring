package tn.esprit.nomprenomclasse.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse.Domain.Vehicule;
import tn.esprit.nomprenomclasse.Services.IVehiculeServices;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeController {
    private final IVehiculeServices iVehiculeServices;

    @PostMapping("add")
    Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @GetMapping("{id}")
    Vehicule afficherVehicule(@PathVariable Long id) {
        return iVehiculeServices.getVehicule(id);
    }

    @PutMapping("{id}")
    Vehicule modifierVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id, vehicule);
    }

    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable Long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @GetMapping
    List<Vehicule> afficherVehicules() {
        return iVehiculeServices.getAll();
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    Vehicule assignEquipementToVehicule(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.assignEquipementToVehicule(idVehicule, idEquipement);
    }
}
