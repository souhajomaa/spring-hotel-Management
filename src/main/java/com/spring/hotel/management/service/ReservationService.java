package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Reservation;

public interface ReservationService {
    Reservation addAndAssignReservationToClientAndChambre(
            Reservation reservation,
            Long clientId,
            String numeroChambre
    );
    //4 changeChambreForReservation
    Reservation changeChambreForReservation(String reservationId, String newNumChambre);
    //🟦 9. Annuler une réservation
    Reservation cancelReservation(String reservationId);

}
