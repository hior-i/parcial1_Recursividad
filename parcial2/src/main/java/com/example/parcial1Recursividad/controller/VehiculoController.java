package com.example.parcial1Recursividad.controller;

import com.example.parcial1Recursividad.comparator.ComparatorTarifa;
import com.example.parcial1Recursividad.model.Estacion;
import com.example.parcial1Recursividad.model.Vehiculos;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

 private Estacion estacion = new Estacion();
   

    @GetMapping("/prioridad-carga")
    public List<Vehiculos> prioridadCarga() {

        List<Vehiculos> lista = estacion.getVehiculos();

        Collections.sort(lista);

        return lista;
    }

    @GetMapping("/tarifa-descendente")
    public List<Vehiculos> tarifaDescendente() {

        List<Vehiculos> lista = estacion.getVehiculos();

        Collections.sort(lista, new TarifaComparator());

        return lista;
    }

}

@RestController

