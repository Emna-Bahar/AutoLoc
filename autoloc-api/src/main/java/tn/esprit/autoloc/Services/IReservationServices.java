package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ReservationResponseDto;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;

public interface IReservationServices {
    Reservation create(Reservation reservation);
    Reservation getReservation(Long id);
    List<Reservation> getReservations();
    Reservation updateReservation(Reservation reservation, Long id);
    void deleteReservation(Long id);
    List<ReservationResponseDto> getReservationsDTO();
    List<ReservationResponseDto> getReservationsByClientDTO(Long idClient);
}
