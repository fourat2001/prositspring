package tn.esprit.nomprenomclasse.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.nomprenomclasse.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
        select res from Reservation res WHERE :d < current_date
    """)
    List<Reservation> afficherReservationParDate(@Param("d") LocalDate date);
}