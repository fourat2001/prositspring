package tn.esprit.nomprenomclasse.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse.Domain.Equipement;
import tn.esprit.nomprenomclasse.Services.IEquipementService;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("equipements")
public class EquipementController {
    private final IEquipementService iEquipementServices;
    @PostMapping("add")
    Equipement createEquipement(@RequestBody Equipement Equipement) {
        return iEquipementServices.addEquipement(Equipement);
    }
    @GetMapping("{id}")
    Equipement afficherEquipement(@PathVariable Long id) {
        return iEquipementServices.getEquipement(id);
    }
    @PutMapping("{id}")
    Equipement modifierEquipement(@PathVariable Long id, @RequestBody Equipement Equipement)
    {
        return iEquipementServices.updateEquipement(id,Equipement);
    }
    @DeleteMapping("{id}")
    void supprimerEquipement(@PathVariable Long id) {
        iEquipementServices.deleteEquipement(id);
    }
    @GetMapping
    List<Equipement> afficherEquipements() {
        return iEquipementServices.getAll();
    }
}
