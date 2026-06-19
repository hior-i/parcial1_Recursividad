package com.example.parcial1Recursividad.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bicicleta extends Vehiculos {

    private int tamano;

    public Bicicleta(String patente, int bateria, double tarifa, int tamano) {
        super(patente, bateria, tarifa);
        this.tamano = tamano;
    }

}


