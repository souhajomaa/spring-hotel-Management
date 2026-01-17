package com.spring.hotel.management.repository;

import com.spring.hotel.management.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    Hotel findByNomHotel(String nomHotel);
    //✅ 5. Liste des hôtels triés par étoiles décroissant
    List<Hotel> findAllByOrderByEtoilesDesc();

}
