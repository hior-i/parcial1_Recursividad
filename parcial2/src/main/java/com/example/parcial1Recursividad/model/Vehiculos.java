package com.example.parcial1Recursividad.model;
import lombok.Setter;
import lombok.Getter;
@Getter
@Setter
public abstract class Vehiculos implements Comparable<Vehiculos> {
    protected String patente;
    protected int bateria;
    protected double tarifa;

        public Vehiculos(String patente, int bateria, double tarifa) {
            this.patente = patente;
            this.bateria = bateria;
            this.tarifa = tarifa;
        }
    
        public String getPatente() {
            return patente;
        }
        public int getBateria() {
            return bateria;
        }
        public double getTarifa() {
            return tarifa;
        }

        @Override
     public int compareTo(Vehiculos otro) {

        return Integer.compare(this.bateria, otro.getBateria());

    }
   

}
