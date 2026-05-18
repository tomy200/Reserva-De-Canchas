package com.reservas.ms_canchas.service;

import com.reservas.ms_canchas.model.Cancha;
import com.reservas.ms_canchas.repository.CanchaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CanchaService {

    @Autowired
    private CanchaRepository canchaRepository;

    public Cancha guardar(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    public List<Cancha> listarTodas() {
        return canchaRepository.findAll();
    }

    public Cancha obtenerPorId(Long id) {
        return canchaRepository.findById(id).orElse(null);
    }
}