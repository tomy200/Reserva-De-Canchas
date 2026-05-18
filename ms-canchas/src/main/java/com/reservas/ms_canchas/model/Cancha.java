package com.reservas.ms_canchas.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "canchas")
public class Cancha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo;
}