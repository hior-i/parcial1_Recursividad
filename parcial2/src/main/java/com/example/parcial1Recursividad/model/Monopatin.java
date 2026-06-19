package com.example.parcial1Recursividad.model;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Monopatin extends Vehiculos {

    private boolean amortiguacion;

    public void Monopatin() {
    }

    public Monopatin(String patente, int bateria, double tarifa, boolean amortiguacion) {
        super(patente, bateria, tarifa);
        this.amortiguacion = amortiguacion;
    }

}



