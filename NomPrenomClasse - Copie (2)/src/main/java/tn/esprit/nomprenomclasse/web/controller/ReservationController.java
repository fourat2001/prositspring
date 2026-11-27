package tn.esprit.nomprenomclasse.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse.Domain.Reservation;
import tn.esprit.nomprenomclasse.Services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping("add")
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @GetMapping("{id}")
    public Reservation afficherReservation(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @PutMapping("{id}")
    public Reservation modifierReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.updateReservation(id, reservation);
    }

    @DeleteMapping("{id}")
    public void supprimerReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

    @GetMapping
    public List<Reservation> afficherReservations() {
        return reservationService.findall();
    }

    @GetMapping("par-date/{date}")
    public List<Reservation> afficherReservationParDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.afficherReservationParDate(date);
    }
}