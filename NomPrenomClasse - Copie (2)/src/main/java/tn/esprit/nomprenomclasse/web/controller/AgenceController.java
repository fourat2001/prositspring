package tn.esprit.nomprenomclasse.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse.Domain.Agence;
import tn.esprit.nomprenomclasse.Services.IAgenceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("agences")
public class AgenceController {
    private final IAgenceService iAgenceServices;
    @PostMapping("add")
    Agence createAgence(@RequestBody Agence Agence) {
        return iAgenceServices.addAgence(Agence);
    }
    @GetMapping("{id}")
    Agence afficherAgence(@PathVariable Long id) {
        return iAgenceServices.getAgence(id);
    }
    @PutMapping("{id}")
    Agence modifierAgence(@PathVariable Long id, @RequestBody Agence Agence)
    {
        return iAgenceServices.updateAgence(id,Agence);
    }
    @DeleteMapping("{id}")
    void supprimerAgence(@PathVariable Long id) {
        iAgenceServices.deleteAgence(id);
    }
    @GetMapping
    List<Agence> afficherAgences() {
        return iAgenceServices.getAll();
    }
}
