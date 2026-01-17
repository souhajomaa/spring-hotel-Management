package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Hotel;
import com.spring.hotel.management.repository.HotelRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService{
    private final HotelRepository hotelRepository;

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
    //✅ 5. Liste des hôtels triés par étoiles décroissant
    @Override
    public List<Hotel> getAllHotelsSortedByStars() {
        return hotelRepository.findAllByOrderByEtoilesDesc();
    }
}
