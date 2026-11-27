package tn.esprit.nomprenomclasse.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.nomprenomclasse.Domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
}
