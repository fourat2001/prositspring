package tn.esprit.nomprenomclasse.Services;

import tn.esprit.nomprenomclasse.Domain.Vehicule;
import java.util.List;

public interface IVehiculeServices {

    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(Long id);

    Vehicule updateVehicule(Long id, Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAll();

    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule enassignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);
}