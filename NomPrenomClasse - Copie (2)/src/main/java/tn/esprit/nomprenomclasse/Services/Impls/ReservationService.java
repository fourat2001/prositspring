package tn.esprit.nomprenomclasse.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.nomprenomclasse.Domain.Reservation;
import tn.esprit.nomprenomclasse.Repository.IReservationRepository;
import tn.esprit.nomprenomclasse.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements IReservationService {

    private final IReservationRepository reservationRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservation non trouvee avec l'id : " + id));
    }

    @Override
    public Reservation updateReservation(Long id, Reservation reservation) {
        reservation.setIdReservation(id);
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> findall() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> afficherReservationParDate(LocalDate date) {
        return reservationRepository.afficherReservationParDate(date);
    }
}