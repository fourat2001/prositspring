
package tn.esprit.nomprenomclasse.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.nomprenomclasse.Domain.Agence;
import tn.esprit.nomprenomclasse.Domain.Equipement;
import tn.esprit.nomprenomclasse.Domain.Vehicule;

import tn.esprit.nomprenomclasse.Repository.IAgenceRepository;
import tn.esprit.nomprenomclasse.Repository.IEquipementRepository;
import tn.esprit.nomprenomclasse.Repository.IVehiculeRepository;

import tn.esprit.nomprenomclasse.Services.IVehiculeServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule non trouvé"));
    }

    @Override
    public Vehicule updateVehicule(Long id, Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable"));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule enassignToAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable"));

        if (vehicule.getAgence() != null &&
                vehicule.getAgence().getIdAgence().equals(idAgence)) {

            vehicule.setAgence(null);
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable"));

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }
}
