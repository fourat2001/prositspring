package tn.esprit.nomprenomclasse.Services;

import tn.esprit.nomprenomclasse.Domain.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation getReservation(Long id);
    Reservation updateReservation(Long id, Reservation reservation);
    void deleteReservation(Long id);
    List<Reservation> getAll();
    List<Reservation> findall();
    List<Reservation> afficherReservationParDate(LocalDate date);
}