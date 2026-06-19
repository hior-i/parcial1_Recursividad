package com.example.parcial1Recursividad.model;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class Estacion {
    private String nombre;
    private List<Vehiculos> vehiculos;

    // Constructor vacío
    public Estacion() {
        vehiculos = new ArrayList<>();
    }

    // Constructor con nombre
    public Estacion(String nombre) {
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
    }

    // Agregar un vehículo a la estación
    public void agregarVehiculo(Vehiculos vehiculo) {
        vehiculos.add(vehiculo);
    }

    // Buscar un vehículo por patente
    public Vehiculos buscarVehiculo(String patente) {

        for (Vehiculos v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(patente)) {
                return v;
            }
        }

        return null;
    }

}
    

