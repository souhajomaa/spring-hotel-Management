package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Chambre;
import com.spring.hotel.management.entity.Client;
import com.spring.hotel.management.entity.Reservation;
import com.spring.hotel.management.entity.StatutReservation;
import com.spring.hotel.management.repository.ChambreRepository;
import com.spring.hotel.management.repository.ClientRepository;
import com.spring.hotel.management.repository.ReservationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;
    private final ReservationRepository reservationRepository;

    @Override
    public Reservation addAndAssignReservationToClientAndChambre(
            Reservation reservation,
            Long clientId,
            String numeroChambre) {

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        Chambre chambre = chambreRepository.findById(numeroChambre)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable"));

        reservation.setClient(client);
        reservation.setChambre(chambre);

        return reservationRepository.save(reservation);
    }

    // 4 Changer la chambre d’une réservation
    @Override
    public Reservation changeChambreForReservation(String reservationId, String newNumChambre) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));

        Chambre newChambre = chambreRepository.findById(newNumChambre)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable"));

        reservation.setChambre(newChambre);

        return reservationRepository.save(reservation);
    }
    //Annuler une réservation

    @Override
    public Reservation cancelReservation(String reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable"));

        reservation.setStatut(StatutReservation.ANNULEE);

        return reservationRepository.save(reservation);
    }
//10. Tâche programmée : annulation automatique
    @Scheduled(cron = "0 0 0 * * *") // tous les jours à minuit
    public void autoCancelPendingReservations() {

        LocalDate limitDate = LocalDate.now().minusDays(2);

        List<Reservation> reservations = reservationRepository
                .findByStatutAndDateArriveeBefore(
                        StatutReservation.EN_ATTENTE,
                        limitDate
                );

        for (Reservation r : reservations) {
            r.setStatut(StatutReservation.ANNULEE);
            reservationRepository.save(r);
        }
    }

}
