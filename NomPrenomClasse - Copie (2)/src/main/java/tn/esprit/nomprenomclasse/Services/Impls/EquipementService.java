package tn.esprit.nomprenomclasse.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.nomprenomclasse.Domain.Equipement;
import tn.esprit.nomprenomclasse.Repository.IEquipementRepository;
import tn.esprit.nomprenomclasse.Services.IEquipementService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementService implements IEquipementService {
    private final IEquipementRepository iEquipementRepository;
    @Override
    public Equipement addEquipement(Equipement Equipement) {
        return iEquipementRepository.save(Equipement) ;
    }

    @Override
    public Equipement getEquipement(Long id) {
        return iEquipementRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Equipement not found"));
    }


    @Override
    public Equipement updateEquipement(Long id, Equipement Equipement) {
        Equipement.setIdEquipement(id);
        return iEquipementRepository.save(Equipement);
    }

    @Override
    public void deleteEquipement(Long id) {
        iEquipementRepository.deleteById(id);
    }

    @Override
    public List<Equipement> getAll() {
        return iEquipementRepository.findAll();
    }
}

