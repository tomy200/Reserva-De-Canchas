package com.reservas.ms_reservas.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idCancha; // Este es el ID que enviamos a ms-canchas para validar
    private String nombreCliente;
    private String fecha;
}