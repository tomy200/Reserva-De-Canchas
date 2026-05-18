package com.reservas.ms_reservas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-canchas")
public interface CanchaClient {

    @GetMapping("/canchas/{id}")
    Object obtenerCanchaPorId(@PathVariable("id") Long id);
} // <--- Solo debe haber UNA llave aquí