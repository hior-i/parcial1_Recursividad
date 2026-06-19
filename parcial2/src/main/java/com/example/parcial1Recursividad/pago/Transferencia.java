package com.example.parcial1Recursividad.pago;
import lombok.Setter;
import lombok.Getter;
@Getter
@Setter

public class Transferencia implements Pago {

    @Override
    public void procesar(double monto) {
        System.out.println("Pago realizado por transferencia por $" + monto);
    }

}

