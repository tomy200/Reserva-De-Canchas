package com.reservas.ms_reservas.service;

import com.reservas.ms_reservas.client.CanchaClient;
import com.reservas.ms_reservas.model.Reserva;
import com.reservas.ms_reservas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private CanchaClient canchaClient;

    public Reserva crearReserva(Reserva reserva) {
        // Llamamos al otro microservicio para ver si la cancha existe
        Object cancha = canchaClient.obtenerCanchaPorId(reserva.getIdCancha());
        if (cancha != null) {
            return reservaRepository.save(reserva);
        }
        throw new RuntimeException("Error: La cancha con ID " + reserva.getIdCancha() + " no existe.");
    }

    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }
}