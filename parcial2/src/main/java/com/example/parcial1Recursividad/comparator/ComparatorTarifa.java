package com.example.parcial1Recursividad.comparator;


import java.util.Comparator;
import com.example.parcial1Recursividad.model.Vehiculos;

public class ComparatorTarifa implements Comparator<Vehiculos> {

    @Override
    public int compare(Vehiculos v1, Vehiculos v2) {

        return Double.compare(v2.getTarifa(), v1.getTarifa());

    }

}