package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Hotel;

import java.util.List;

public interface HotelService {
    Hotel addHotel(Hotel hotel);
    List<Hotel> getAllHotelsSortedByStars();
}
