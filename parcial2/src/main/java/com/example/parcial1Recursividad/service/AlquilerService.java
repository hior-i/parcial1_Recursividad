package com.example.parcial1Recursividad.service;

import com.example.parcial1Recursividad.excepciones.BateriaInsuficiente;
import com.example.parcial1Recursividad.excepciones.VehiculoNoEncontrado;
import com.example.parcial1Recursividad.model.Estacion;
import com.example.parcial1Recursividad.model.Vehiculos;

public class AlquilerService {

    // Buscar un vehículo por patente
    public Vehiculos buscarVehiculo(Estacion estacion, String patente)
            throws VehiculoNoEncontrado {

        Vehiculos vehiculo = estacion.buscarVehiculo(patente);

        if (vehiculo == null) {
            throw new VehiculoNoEncontrado(
                    "No existe un vehículo con la patente: " + patente);
        }

        return vehiculo;
    }

    // Verificar batería
    public void verificarBateria(Vehiculos vehiculo)
            throws BateriaInsuficiente {

        if (vehiculo.getBateria() < 20) {
            throw new BateriaInsuficiente(
                    "El vehículo tiene batería insuficiente.");
        }
    }

    // Alquilar vehículo
    public Vehiculos alquilarVehiculo(Estacion estacion, String patente)
            throws VehiculoNoEncontrado, BateriaInsuficiente {

        Vehiculos vehiculo = buscarVehiculo(estacion, patente);

        verificarBateria(vehiculo);

        estacion.getVehiculos().remove(vehiculo);

        return vehiculo;
    }

}