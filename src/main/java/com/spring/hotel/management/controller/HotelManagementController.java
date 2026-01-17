package com.spring.hotel.management.controller;

import com.spring.hotel.management.entity.Chambre;
import com.spring.hotel.management.entity.Client;
import com.spring.hotel.management.entity.Hotel;
import com.spring.hotel.management.entity.Reservation;
import com.spring.hotel.management.service.ChambreService;
import com.spring.hotel.management.service.ClientService;
import com.spring.hotel.management.service.HotelService;
import com.spring.hotel.management.service.ReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/hotel")
public class HotelManagementController {
    private final ClientService clientService;
    private final HotelService hotelService;
 private final ChambreService chambreService;
    private final ReservationService reservationService;

    @PostMapping("/clients")
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @PostMapping("/hotels")
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return hotelService.addHotel(hotel);
    }

    @PostMapping("/add-and-assign")
    public Chambre addAndAssignChambresToHotel(@RequestBody List<Chambre> chambres) {
        return chambreService.addAndAssignChambresToHotel(chambres);
    }

    @PostMapping("/add/{clientId}/{numeroChambre}")
    public Reservation addReservation(
            @RequestBody Reservation reservation,
            @PathVariable Long clientId,
            @PathVariable String numeroChambre) {

        return reservationService
                .addAndAssignReservationToClientAndChambre(
                        reservation, clientId, numeroChambre);
    }
}
