package com.spring.hotel.management.aspect;

import com.spring.hotel.management.entity.Reservation;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ReservationAspect {

    @Before("execution(* com.spring.hotel.management.service.ReservationService.add*(..)) && args(reservation,..)")
    public void validateReservationDates(Reservation reservation) {

        if (!reservation.getDateArrivee()
                .isBefore(reservation.getDateDepart())) {

            throw new RuntimeException(
                    "Date d’arrivée doit être avant la date de départ"
            );
        }
    }
}
