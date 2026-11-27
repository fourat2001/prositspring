package tn.esprit.nomprenomclasse.Services;

import tn.esprit.nomprenomclasse.Domain.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement addEquipement(Equipement equipement);
    Equipement getEquipement(Long id);
    Equipement updateEquipement(Long id, Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAll();
}
