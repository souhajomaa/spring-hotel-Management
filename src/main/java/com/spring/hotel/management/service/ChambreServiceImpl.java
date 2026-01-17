package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Chambre;
import com.spring.hotel.management.entity.Hotel;
import com.spring.hotel.management.repository.ChambreRepository;
import com.spring.hotel.management.repository.HotelRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
@Slf4j
public class ChambreServiceImpl implements ChambreService {

    private final ChambreRepository chambreRepository;
    private final HotelRepository hotelRepository;
    @Override
    public Chambre addAndAssignChambresToHotel(List<Chambre> chambres) {

        Chambre lastChambre = null;

        for (Chambre chambre : chambres) {

            if (chambre.getHotel() == null ||
                    chambre.getHotel().getNomHotel() == null) {
                throw new RuntimeException("Hotel information missing");
            }

            Hotel hotel = hotelRepository
                    .findByNomHotel(chambre.getHotel().getNomHotel());

            if (hotel == null) {
                throw new RuntimeException("Hotel not found");
            }

            chambre.setHotel(hotel);
            lastChambre = chambreRepository.save(chambre);
        }

        return lastChambre;
    }

}
