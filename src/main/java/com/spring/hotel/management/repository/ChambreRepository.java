package com.spring.hotel.management.repository;

import com.spring.hotel.management.entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChambreRepository extends JpaRepository<Chambre, String> {
}
