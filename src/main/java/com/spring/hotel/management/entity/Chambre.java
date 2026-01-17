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

public class Chambre {
    @Id
    private String numeroChambre;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeChambre;

    private double prixNuit;

    @ManyToOne(fetch = FetchType.EAGER)
    private Hotel hotel;

    @OneToMany(
            mappedBy = "chambre",
            cascade = CascadeType.ALL
    )
    private List<Reservation> reservations;
}
