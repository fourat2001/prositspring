package tn.esprit.nomprenomclasse.Services;

import tn.esprit.nomprenomclasse.Domain.Agence;
import tn.esprit.nomprenomclasse.Domain.Vehicule;

import java.util.List;

public interface IAgenceService {
    Agence addAgence(Agence Agence);
    Agence getAgence(Long id);
    Agence updateAgence(Long id, Agence Agence);
    void deleteAgence(Long id);
    List<Agence> getAll();
}
