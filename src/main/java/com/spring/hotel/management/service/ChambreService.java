package com.spring.hotel.management.service;

import com.spring.hotel.management.entity.Chambre;

import java.util.List;

public interface ChambreService {

     Chambre addAndAssignChambresToHotel(List<Chambre> chambres);

}
