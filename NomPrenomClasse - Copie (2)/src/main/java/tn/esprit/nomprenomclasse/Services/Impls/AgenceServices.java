package tn.esprit.nomprenomclasse.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.nomprenomclasse.Domain.Agence;
import tn.esprit.nomprenomclasse.Domain.Vehicule;
import tn.esprit.nomprenomclasse.Repository.IAgenceRepository;
import tn.esprit.nomprenomclasse.Services.IAgenceService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceService {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence addAgence(Agence Agence) {
        return iAgenceRepository.save(Agence) ;
    }

    @Override
    public Agence getAgence(Long id) {
        return iAgenceRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Agence not found"));
    }


    @Override
    public Agence updateAgence(Long id, Agence Agence) {
        return iAgenceRepository.save(Agence);
    }

    @Override
    public void deleteAgence(Long id) {
        iAgenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAll() {
        return iAgenceRepository.findAll();
    }


}
