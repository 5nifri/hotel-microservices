package com.hotel.chambre_service;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "chambres")
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String type; // SIMPLE, DOUBLE, SUITE
    private double prix;
    private boolean disponible;
}