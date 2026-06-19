package com.example.parcial1Recursividad.pago;

//import java.util.Scanner;


public class Tarjeta implements Pago {
    @Override
    public void procesar(double monto) {
        System.out.println("Pago realizado por transferencia por $" + monto);
    }

}
