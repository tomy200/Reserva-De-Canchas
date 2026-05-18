package com.reservas.ms_canchas.controller; // Asegúrate de que el package sea correcto

import com.reservas.ms_canchas.model.Cancha;
import com.reservas.ms_canchas.service.CanchaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // <--- ¡ESTA ANOTACIÓN ES VITAL!
@RequestMapping("/canchas") // <--- AQUÍ DEFINES LA RUTA
public class CanchaController {

    @Autowired
    private CanchaService canchaService;

    @PostMapping // <--- PARA EL MÉTODO POST
    public Cancha crear(@RequestBody Cancha cancha) {
        return canchaService.guardar(cancha);
    }

    @GetMapping
    public List<Cancha> listar() {
        return canchaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Cancha obtenerPorId(@PathVariable Long id) {
        return canchaService.obtenerPorId(id);
    }
}