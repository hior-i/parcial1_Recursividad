package com.example.parcial1Recursividad.controller;

import com.example.parcial1Recursividad.excepciones.BateriaInsuficiente;
import com.example.parcial1Recursividad.excepciones.VehiculoNoEncontrado;
import com.example.parcial1Recursividad.model.Estacion;
import com.example.parcial1Recursividad.model.Vehiculos;
import com.example.parcial1Recursividad.service.AlquilerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alquileres")
public class AlquilerController {

    private AlquilerService alquilerService = new AlquilerService();

    @PostMapping("/desbloquear")
    public String desbloquear(@RequestParam String patente)
            throws VehiculoNoEncontrado, BateriaInsuficiente {

        Estacion estacion = new Estacion();

        Vehiculos vehiculo = alquilerService.alquilarVehiculo(estacion, patente);

        return "Vehículo " + vehiculo.getPatente() + " desbloqueado correctamente.";
    }

    @PostMapping("/finalizar")
    public String finalizar(@RequestParam String patente) {

        return "Alquiler del vehículo " + patente + " finalizado correctamente.";

    }

}
