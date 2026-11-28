package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.Services.IReservationServices;
import tn.esprit.autoloc.domain.Reservation;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Reservation")
public class ReservationRestController {

    private final IReservationServices reservationServices;

    @PostMapping("/ajouterReservation")
    Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationServices.create(reservation);
    }

    @GetMapping("/afficherReservation/{idReservation}")
    Reservation afficherReservation(@PathVariable("idReservation") Long id) {
        return reservationServices.getReservation(id);
    }

    @GetMapping("/afficherListReservation")
    List<Reservation> afficherListReservation() {
        return reservationServices.getReservations();
    }

    @PutMapping("/modifierReservation/{idReservation}")
    Reservation modifierReservation(@RequestBody Reservation reservation, @PathVariable("idReservation") Long id) {
        return reservationServices.updateReservation(reservation, id);
    }

    @DeleteMapping("/supprimerReservation/{idReservation}")
    void supprimerReservation(@PathVariable("idReservation") Long id) {
        reservationServices.deleteReservation(id);
    }

    @GetMapping("/getReservationsDTO")
    public List<ReservationResponseDto> getReservationsDTO() {
        return reservationServices.getReservationsDTO();
    }

    @GetMapping("/getReservationsByClientDTO/{idClient}")
    public List<ReservationResponseDto> getReservationsByClientDTO(@PathVariable("idClient") Long idClient) {
        return reservationServices.getReservationsByClientDTO(idClient);
    }
}