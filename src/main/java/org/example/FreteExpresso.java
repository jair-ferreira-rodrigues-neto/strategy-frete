package org.example;

public class FreteExpresso implements EstrategiaFrete {
    @Override
    public double calcular(double distanciaEmKm) {
        return distanciaEmKm * 3.00;
    }
}