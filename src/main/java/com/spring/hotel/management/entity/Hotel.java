package com.spring.hotel.management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.Id;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHotel;

    private String nomHotel;
    private String adresse;
    private int etoiles;

    @OneToMany(
            mappedBy = "hotel",
            cascade = CascadeType.ALL
    )
    private List<Chambre> chambres;

}
